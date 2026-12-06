package defpackage;
public final class ege {
    public static final ege b = new ege((byte) 0);
    public static final ege c = new ege((byte) 1);
    public static final ege d = new ege((byte) 2);
    public static final ege e = new ege((byte) 3);
    public static final ege f = new ege((byte) 4);
    public static final ege g = new ege((byte) 5);
    public static final ege h = new ege((byte) 6);
    public static final ege i = new ege((byte) 7);
    public final byte a;

    public ege(byte b2) {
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
                                r4 = gee.REASON_INVALID;
                            }
                        } else {
                            r4 = gee.REASON_UPGRADE;
                        }
                    } else {
                        r4 = gee.REASON_MISSING;
                    }
                } else {
                    r4 = gee.REASON_UNKNOWN;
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
                                r4 = iee.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = iee.RESULT_FAIL;
                        }
                    } else {
                        r4 = iee.RESULT_SUCCESS;
                    }
                } else {
                    r4 = iee.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = lee.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = lee.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = lee.CLASSIFICATION_UNKNOWN;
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
                                r4 = mee.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = mee.LANDMARK_ALL;
                        }
                    } else {
                        r4 = mee.LANDMARK_NONE;
                    }
                } else {
                    r4 = mee.LANDMARK_UNKNOWN;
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
                                r4 = nee.MODE_SELFIE;
                            }
                        } else {
                            r4 = nee.MODE_FAST;
                        }
                    } else {
                        r4 = nee.MODE_ACCURATE;
                    }
                } else {
                    r4 = nee.MODE_UNKNOWN;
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
                                r4 = see.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = see.FORMAT_RGB8;
                        }
                    } else {
                        r4 = see.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = see.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = cpe.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = cpe.CODE_128;
                        break;
                    case 2:
                        r4 = cpe.CODE_39;
                        break;
                    case 3:
                        r4 = cpe.CODE_93;
                        break;
                    case 4:
                        r4 = cpe.CODABAR;
                        break;
                    case 5:
                        r4 = cpe.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = cpe.EAN_13;
                        break;
                    case 7:
                        r4 = cpe.EAN_8;
                        break;
                    case 8:
                        r4 = cpe.ITF;
                        break;
                    case 9:
                        r4 = cpe.QR_CODE;
                        break;
                    case 10:
                        r4 = cpe.UPC_A;
                        break;
                    case 11:
                        r4 = cpe.UPC_E;
                        break;
                    case 12:
                        r4 = cpe.PDF417;
                        break;
                    case 13:
                        r4 = cpe.AZTEC;
                        break;
                    case 14:
                        r4 = cpe.DATABAR;
                        break;
                    case 16:
                        r4 = cpe.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = tpe.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = tpe.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = tpe.EMAIL;
                        break;
                    case 3:
                        r4 = tpe.ISBN;
                        break;
                    case 4:
                        r4 = tpe.PHONE;
                        break;
                    case 5:
                        r4 = tpe.PRODUCT;
                        break;
                    case 6:
                        r4 = tpe.SMS;
                        break;
                    case 7:
                        r4 = tpe.TEXT;
                        break;
                    case 8:
                        r4 = tpe.URL;
                        break;
                    case 9:
                        r4 = tpe.WIFI;
                        break;
                    case 10:
                        r4 = tpe.GEO;
                        break;
                    case 11:
                        r4 = tpe.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = tpe.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = tpe.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
