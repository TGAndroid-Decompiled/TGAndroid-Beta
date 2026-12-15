package defpackage;
public final class iie {
    public static final iie b = new iie((byte) 0);
    public static final iie c = new iie((byte) 1);
    public static final iie d = new iie((byte) 2);
    public static final iie e = new iie((byte) 3);
    public static final iie f = new iie((byte) 4);
    public static final iie g = new iie((byte) 5);
    public static final iie h = new iie((byte) 6);
    public static final iie i = new iie((byte) 7);
    public final byte a;

    public iie(byte b2) {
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
                                r4 = kge.REASON_INVALID;
                            }
                        } else {
                            r4 = kge.REASON_UPGRADE;
                        }
                    } else {
                        r4 = kge.REASON_MISSING;
                    }
                } else {
                    r4 = kge.REASON_UNKNOWN;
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
                                r4 = mge.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = mge.RESULT_FAIL;
                        }
                    } else {
                        r4 = mge.RESULT_SUCCESS;
                    }
                } else {
                    r4 = mge.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = pge.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = pge.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = pge.CLASSIFICATION_UNKNOWN;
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
                                r4 = qge.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = qge.LANDMARK_ALL;
                        }
                    } else {
                        r4 = qge.LANDMARK_NONE;
                    }
                } else {
                    r4 = qge.LANDMARK_UNKNOWN;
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
                                r4 = rge.MODE_SELFIE;
                            }
                        } else {
                            r4 = rge.MODE_FAST;
                        }
                    } else {
                        r4 = rge.MODE_ACCURATE;
                    }
                } else {
                    r4 = rge.MODE_UNKNOWN;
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
                                r4 = wge.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = wge.FORMAT_RGB8;
                        }
                    } else {
                        r4 = wge.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = wge.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = gre.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = gre.CODE_128;
                        break;
                    case 2:
                        r4 = gre.CODE_39;
                        break;
                    case 3:
                        r4 = gre.CODE_93;
                        break;
                    case 4:
                        r4 = gre.CODABAR;
                        break;
                    case 5:
                        r4 = gre.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = gre.EAN_13;
                        break;
                    case 7:
                        r4 = gre.EAN_8;
                        break;
                    case 8:
                        r4 = gre.ITF;
                        break;
                    case 9:
                        r4 = gre.QR_CODE;
                        break;
                    case 10:
                        r4 = gre.UPC_A;
                        break;
                    case 11:
                        r4 = gre.UPC_E;
                        break;
                    case 12:
                        r4 = gre.PDF417;
                        break;
                    case 13:
                        r4 = gre.AZTEC;
                        break;
                    case 14:
                        r4 = gre.DATABAR;
                        break;
                    case 16:
                        r4 = gre.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = xre.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = xre.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = xre.EMAIL;
                        break;
                    case 3:
                        r4 = xre.ISBN;
                        break;
                    case 4:
                        r4 = xre.PHONE;
                        break;
                    case 5:
                        r4 = xre.PRODUCT;
                        break;
                    case 6:
                        r4 = xre.SMS;
                        break;
                    case 7:
                        r4 = xre.TEXT;
                        break;
                    case 8:
                        r4 = xre.URL;
                        break;
                    case 9:
                        r4 = xre.WIFI;
                        break;
                    case 10:
                        r4 = xre.GEO;
                        break;
                    case 11:
                        r4 = xre.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = xre.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = xre.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
