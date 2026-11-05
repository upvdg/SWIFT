def pixelSizeMicrons = "2.0"

selectObjectsByClassification("yolo_box");
removeSelectedObjects()

selectObjectsByClassification("SAM2_organoid");
organoid_annots = getSelectedObjects()
removeAnnotations()

organoid_detections = organoid_annots.collect{  
    detection = PathObjects.createDetectionObject(it.getROI(), null )  
    detection.setName(it.getName())
    return detection
    }
currentHierarchy.addObjects(organoid_detections)

selectDetections()
addShapeMeasurements("AREA", "LENGTH", "CIRCULARITY", "SOLIDITY", "MAX_DIAMETER", "MIN_DIAMETER")

selectDetections()
runPlugin('qupath.lib.algorithms.IntensityFeaturesPlugin', '{"pixelSizeMicrons":'+pixelSizeMicrons+',"region":"ROI","tileSizeMicrons":25.0,"channel1":true,"doMean":true,"doStdDev":true,"doMinMax":true,"doMedian":true,"doHaralick":false,"haralickMin":NaN,"haralickMax":NaN,"haralickDistance":1,"haralickBins":32}')
