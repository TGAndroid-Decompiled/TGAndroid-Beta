package defpackage;
public final class cbe {
    public static final cbe b = new cbe((byte) 0);
    public static final cbe c = new cbe((byte) 1);
    public static final cbe d = new cbe((byte) 2);
    public static final cbe e = new cbe((byte) 3);
    public static final cbe f = new cbe((byte) 4);
    public static final cbe g = new cbe((byte) 5);
    public static final cbe h = new cbe((byte) 6);
    public static final cbe i = new cbe((byte) 7);
    public final byte a;

    public cbe(byte b2) {
        this.a = b2;
    }

    public final boolean a(int i2) {
        bwe bweVar = null;
        switch (this.a) {
            case 0:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                bweVar = e9e.REASON_INVALID;
                            }
                        } else {
                            bweVar = e9e.REASON_UPGRADE;
                        }
                    } else {
                        bweVar = e9e.REASON_MISSING;
                    }
                } else {
                    bweVar = e9e.REASON_UNKNOWN;
                }
                if (bweVar == null) {
                    return false;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                bweVar = g9e.RESULT_SKIPPED;
                            }
                        } else {
                            bweVar = g9e.RESULT_FAIL;
                        }
                    } else {
                        bweVar = g9e.RESULT_SUCCESS;
                    }
                } else {
                    bweVar = g9e.RESULT_UNKNOWN;
                }
                if (bweVar == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            bweVar = j9e.CLASSIFICATION_ALL;
                        }
                    } else {
                        bweVar = j9e.CLASSIFICATION_NONE;
                    }
                } else {
                    bweVar = j9e.CLASSIFICATION_UNKNOWN;
                }
                if (bweVar == null) {
                    return false;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                bweVar = k9e.LANDMARK_CONTOUR;
                            }
                        } else {
                            bweVar = k9e.LANDMARK_ALL;
                        }
                    } else {
                        bweVar = k9e.LANDMARK_NONE;
                    }
                } else {
                    bweVar = k9e.LANDMARK_UNKNOWN;
                }
                if (bweVar == null) {
                    return false;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                bweVar = l9e.MODE_SELFIE;
                            }
                        } else {
                            bweVar = l9e.MODE_FAST;
                        }
                    } else {
                        bweVar = l9e.MODE_ACCURATE;
                    }
                } else {
                    bweVar = l9e.MODE_UNKNOWN;
                }
                if (bweVar == null) {
                    return false;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                bweVar = q9e.FORMAT_MONOCHROME;
                            }
                        } else {
                            bweVar = q9e.FORMAT_RGB8;
                        }
                    } else {
                        bweVar = q9e.FORMAT_LUMINANCE;
                    }
                } else {
                    bweVar = q9e.FORMAT_UNKNOWN;
                }
                if (bweVar == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        bweVar = ake.UNRECOGNIZED;
                        break;
                    case 1:
                        bweVar = ake.CODE_128;
                        break;
                    case 2:
                        bweVar = ake.CODE_39;
                        break;
                    case 3:
                        bweVar = ake.CODE_93;
                        break;
                    case 4:
                        bweVar = ake.CODABAR;
                        break;
                    case 5:
                        bweVar = ake.DATA_MATRIX;
                        break;
                    case 6:
                        bweVar = ake.EAN_13;
                        break;
                    case 7:
                        bweVar = ake.EAN_8;
                        break;
                    case 8:
                        bweVar = ake.ITF;
                        break;
                    case 9:
                        bweVar = ake.QR_CODE;
                        break;
                    case 10:
                        bweVar = ake.UPC_A;
                        break;
                    case 11:
                        bweVar = ake.UPC_E;
                        break;
                    case 12:
                        bweVar = ake.PDF417;
                        break;
                    case 13:
                        bweVar = ake.AZTEC;
                        break;
                    case 14:
                        bweVar = ake.DATABAR;
                        break;
                    case 16:
                        bweVar = ake.TEZ_CODE;
                        break;
                }
                if (bweVar == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        bweVar = rke.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        bweVar = rke.CONTACT_INFO;
                        break;
                    case 2:
                        bweVar = rke.EMAIL;
                        break;
                    case 3:
                        bweVar = rke.ISBN;
                        break;
                    case 4:
                        bweVar = rke.PHONE;
                        break;
                    case 5:
                        bweVar = rke.PRODUCT;
                        break;
                    case 6:
                        bweVar = rke.SMS;
                        break;
                    case 7:
                        bweVar = rke.TEXT;
                        break;
                    case 8:
                        bweVar = rke.URL;
                        break;
                    case 9:
                        bweVar = rke.WIFI;
                        break;
                    case 10:
                        bweVar = rke.GEO;
                        break;
                    case 11:
                        bweVar = rke.CALENDAR_EVENT;
                        break;
                    case 12:
                        bweVar = rke.DRIVER_LICENSE;
                        break;
                    case 13:
                        bweVar = rke.BOARDING_PASS;
                        break;
                }
                if (bweVar == null) {
                    return false;
                }
                return true;
        }
    }
}
