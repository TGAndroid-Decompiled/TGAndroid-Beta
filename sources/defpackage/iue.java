package defpackage;
public final class iue {
    public static final iue b = new iue((byte) 0);
    public static final iue c = new iue((byte) 1);
    public static final iue d = new iue((byte) 2);
    public static final iue e = new iue((byte) 3);
    public static final iue f = new iue((byte) 4);
    public static final iue g = new iue((byte) 5);
    public static final iue h = new iue((byte) 6);
    public static final iue i = new iue((byte) 7);
    public final byte a;

    public iue(byte b2) {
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
                                r4 = kse.REASON_INVALID;
                            }
                        } else {
                            r4 = kse.REASON_UPGRADE;
                        }
                    } else {
                        r4 = kse.REASON_MISSING;
                    }
                } else {
                    r4 = kse.REASON_UNKNOWN;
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
                                r4 = mse.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = mse.RESULT_FAIL;
                        }
                    } else {
                        r4 = mse.RESULT_SUCCESS;
                    }
                } else {
                    r4 = mse.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = pse.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = pse.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = pse.CLASSIFICATION_UNKNOWN;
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
                                r4 = qse.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = qse.LANDMARK_ALL;
                        }
                    } else {
                        r4 = qse.LANDMARK_NONE;
                    }
                } else {
                    r4 = qse.LANDMARK_UNKNOWN;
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
                                r4 = rse.MODE_SELFIE;
                            }
                        } else {
                            r4 = rse.MODE_FAST;
                        }
                    } else {
                        r4 = rse.MODE_ACCURATE;
                    }
                } else {
                    r4 = rse.MODE_UNKNOWN;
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
                                r4 = wse.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = wse.FORMAT_RGB8;
                        }
                    } else {
                        r4 = wse.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = wse.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = f3f.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = f3f.CODE_128;
                        break;
                    case 2:
                        r4 = f3f.CODE_39;
                        break;
                    case 3:
                        r4 = f3f.CODE_93;
                        break;
                    case 4:
                        r4 = f3f.CODABAR;
                        break;
                    case 5:
                        r4 = f3f.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = f3f.EAN_13;
                        break;
                    case 7:
                        r4 = f3f.EAN_8;
                        break;
                    case 8:
                        r4 = f3f.ITF;
                        break;
                    case 9:
                        r4 = f3f.QR_CODE;
                        break;
                    case 10:
                        r4 = f3f.UPC_A;
                        break;
                    case 11:
                        r4 = f3f.UPC_E;
                        break;
                    case 12:
                        r4 = f3f.PDF417;
                        break;
                    case 13:
                        r4 = f3f.AZTEC;
                        break;
                    case 14:
                        r4 = f3f.DATABAR;
                        break;
                    case 16:
                        r4 = f3f.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = w3f.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = w3f.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = w3f.EMAIL;
                        break;
                    case 3:
                        r4 = w3f.ISBN;
                        break;
                    case 4:
                        r4 = w3f.PHONE;
                        break;
                    case 5:
                        r4 = w3f.PRODUCT;
                        break;
                    case 6:
                        r4 = w3f.SMS;
                        break;
                    case 7:
                        r4 = w3f.TEXT;
                        break;
                    case 8:
                        r4 = w3f.URL;
                        break;
                    case 9:
                        r4 = w3f.WIFI;
                        break;
                    case 10:
                        r4 = w3f.GEO;
                        break;
                    case 11:
                        r4 = w3f.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = w3f.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = w3f.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
