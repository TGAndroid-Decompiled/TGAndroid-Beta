package defpackage;
public final class kee {
    public static final kee b = new kee((byte) 0);
    public static final kee c = new kee((byte) 1);
    public static final kee d = new kee((byte) 2);
    public static final kee e = new kee((byte) 3);
    public static final kee f = new kee((byte) 4);
    public static final kee g = new kee((byte) 5);
    public static final kee h = new kee((byte) 6);
    public static final kee i = new kee((byte) 7);
    public final byte a;

    public kee(byte b2) {
        this.a = b2;
    }

    public final boolean a(int i2) {
        Enum r4 = null;
        switch (this.a) {
            case 0:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r4 = mce.REASON_INVALID;
                            }
                        } else {
                            r4 = mce.REASON_UPGRADE;
                        }
                    } else {
                        r4 = mce.REASON_MISSING;
                    }
                } else {
                    r4 = mce.REASON_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r4 = oce.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = oce.RESULT_FAIL;
                        }
                    } else {
                        r4 = oce.RESULT_SUCCESS;
                    }
                } else {
                    r4 = oce.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = rce.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = rce.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = rce.CLASSIFICATION_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r4 = sce.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = sce.LANDMARK_ALL;
                        }
                    } else {
                        r4 = sce.LANDMARK_NONE;
                    }
                } else {
                    r4 = sce.LANDMARK_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r4 = tce.MODE_SELFIE;
                            }
                        } else {
                            r4 = tce.MODE_FAST;
                        }
                    } else {
                        r4 = tce.MODE_ACCURATE;
                    }
                } else {
                    r4 = tce.MODE_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r4 = yce.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = yce.FORMAT_RGB8;
                        }
                    } else {
                        r4 = yce.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = yce.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = ine.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = ine.CODE_128;
                        break;
                    case 2:
                        r4 = ine.CODE_39;
                        break;
                    case 3:
                        r4 = ine.CODE_93;
                        break;
                    case 4:
                        r4 = ine.CODABAR;
                        break;
                    case 5:
                        r4 = ine.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = ine.EAN_13;
                        break;
                    case 7:
                        r4 = ine.EAN_8;
                        break;
                    case 8:
                        r4 = ine.ITF;
                        break;
                    case 9:
                        r4 = ine.QR_CODE;
                        break;
                    case 10:
                        r4 = ine.UPC_A;
                        break;
                    case 11:
                        r4 = ine.UPC_E;
                        break;
                    case 12:
                        r4 = ine.PDF417;
                        break;
                    case 13:
                        r4 = ine.AZTEC;
                        break;
                    case 14:
                        r4 = ine.DATABAR;
                        break;
                    case 16:
                        r4 = ine.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = zne.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = zne.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = zne.EMAIL;
                        break;
                    case 3:
                        r4 = zne.ISBN;
                        break;
                    case 4:
                        r4 = zne.PHONE;
                        break;
                    case 5:
                        r4 = zne.PRODUCT;
                        break;
                    case 6:
                        r4 = zne.SMS;
                        break;
                    case 7:
                        r4 = zne.TEXT;
                        break;
                    case 8:
                        r4 = zne.URL;
                        break;
                    case 9:
                        r4 = zne.WIFI;
                        break;
                    case 10:
                        r4 = zne.GEO;
                        break;
                    case 11:
                        r4 = zne.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = zne.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = zne.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
