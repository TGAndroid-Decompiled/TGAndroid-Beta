package defpackage;
public final class lde {
    public static final lde b = new lde((byte) 0);
    public static final lde c = new lde((byte) 1);
    public static final lde d = new lde((byte) 2);
    public static final lde e = new lde((byte) 3);
    public static final lde f = new lde((byte) 4);
    public static final lde g = new lde((byte) 5);
    public static final lde h = new lde((byte) 6);
    public static final lde i = new lde((byte) 7);
    public final byte a;

    public lde(byte b2) {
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
                                r4 = nbe.REASON_INVALID;
                            }
                        } else {
                            r4 = nbe.REASON_UPGRADE;
                        }
                    } else {
                        r4 = nbe.REASON_MISSING;
                    }
                } else {
                    r4 = nbe.REASON_UNKNOWN;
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
                                r4 = pbe.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = pbe.RESULT_FAIL;
                        }
                    } else {
                        r4 = pbe.RESULT_SUCCESS;
                    }
                } else {
                    r4 = pbe.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = sbe.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = sbe.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = sbe.CLASSIFICATION_UNKNOWN;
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
                                r4 = tbe.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = tbe.LANDMARK_ALL;
                        }
                    } else {
                        r4 = tbe.LANDMARK_NONE;
                    }
                } else {
                    r4 = tbe.LANDMARK_UNKNOWN;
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
                                r4 = ube.MODE_SELFIE;
                            }
                        } else {
                            r4 = ube.MODE_FAST;
                        }
                    } else {
                        r4 = ube.MODE_ACCURATE;
                    }
                } else {
                    r4 = ube.MODE_UNKNOWN;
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
                                r4 = zbe.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = zbe.FORMAT_RGB8;
                        }
                    } else {
                        r4 = zbe.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = zbe.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = jme.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = jme.CODE_128;
                        break;
                    case 2:
                        r4 = jme.CODE_39;
                        break;
                    case 3:
                        r4 = jme.CODE_93;
                        break;
                    case 4:
                        r4 = jme.CODABAR;
                        break;
                    case 5:
                        r4 = jme.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = jme.EAN_13;
                        break;
                    case 7:
                        r4 = jme.EAN_8;
                        break;
                    case 8:
                        r4 = jme.ITF;
                        break;
                    case 9:
                        r4 = jme.QR_CODE;
                        break;
                    case 10:
                        r4 = jme.UPC_A;
                        break;
                    case 11:
                        r4 = jme.UPC_E;
                        break;
                    case 12:
                        r4 = jme.PDF417;
                        break;
                    case 13:
                        r4 = jme.AZTEC;
                        break;
                    case 14:
                        r4 = jme.DATABAR;
                        break;
                    case 16:
                        r4 = jme.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = ane.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = ane.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = ane.EMAIL;
                        break;
                    case 3:
                        r4 = ane.ISBN;
                        break;
                    case 4:
                        r4 = ane.PHONE;
                        break;
                    case 5:
                        r4 = ane.PRODUCT;
                        break;
                    case 6:
                        r4 = ane.SMS;
                        break;
                    case 7:
                        r4 = ane.TEXT;
                        break;
                    case 8:
                        r4 = ane.URL;
                        break;
                    case 9:
                        r4 = ane.WIFI;
                        break;
                    case 10:
                        r4 = ane.GEO;
                        break;
                    case 11:
                        r4 = ane.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = ane.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = ane.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
