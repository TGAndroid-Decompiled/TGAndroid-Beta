package defpackage;
public final class kde {
    public static final kde b = new kde((byte) 0);
    public static final kde c = new kde((byte) 1);
    public static final kde d = new kde((byte) 2);
    public static final kde e = new kde((byte) 3);
    public static final kde f = new kde((byte) 4);
    public static final kde g = new kde((byte) 5);
    public static final kde h = new kde((byte) 6);
    public static final kde i = new kde((byte) 7);
    public final byte a;

    public kde(byte b2) {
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
                                r4 = mbe.REASON_INVALID;
                            }
                        } else {
                            r4 = mbe.REASON_UPGRADE;
                        }
                    } else {
                        r4 = mbe.REASON_MISSING;
                    }
                } else {
                    r4 = mbe.REASON_UNKNOWN;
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
                                r4 = obe.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = obe.RESULT_FAIL;
                        }
                    } else {
                        r4 = obe.RESULT_SUCCESS;
                    }
                } else {
                    r4 = obe.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = rbe.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = rbe.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = rbe.CLASSIFICATION_UNKNOWN;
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
                                r4 = sbe.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = sbe.LANDMARK_ALL;
                        }
                    } else {
                        r4 = sbe.LANDMARK_NONE;
                    }
                } else {
                    r4 = sbe.LANDMARK_UNKNOWN;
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
                                r4 = tbe.MODE_SELFIE;
                            }
                        } else {
                            r4 = tbe.MODE_FAST;
                        }
                    } else {
                        r4 = tbe.MODE_ACCURATE;
                    }
                } else {
                    r4 = tbe.MODE_UNKNOWN;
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
                                r4 = ybe.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = ybe.FORMAT_RGB8;
                        }
                    } else {
                        r4 = ybe.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = ybe.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = ime.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = ime.CODE_128;
                        break;
                    case 2:
                        r4 = ime.CODE_39;
                        break;
                    case 3:
                        r4 = ime.CODE_93;
                        break;
                    case 4:
                        r4 = ime.CODABAR;
                        break;
                    case 5:
                        r4 = ime.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = ime.EAN_13;
                        break;
                    case 7:
                        r4 = ime.EAN_8;
                        break;
                    case 8:
                        r4 = ime.ITF;
                        break;
                    case 9:
                        r4 = ime.QR_CODE;
                        break;
                    case 10:
                        r4 = ime.UPC_A;
                        break;
                    case 11:
                        r4 = ime.UPC_E;
                        break;
                    case 12:
                        r4 = ime.PDF417;
                        break;
                    case 13:
                        r4 = ime.AZTEC;
                        break;
                    case 14:
                        r4 = ime.DATABAR;
                        break;
                    case 16:
                        r4 = ime.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = zme.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = zme.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = zme.EMAIL;
                        break;
                    case 3:
                        r4 = zme.ISBN;
                        break;
                    case 4:
                        r4 = zme.PHONE;
                        break;
                    case 5:
                        r4 = zme.PRODUCT;
                        break;
                    case 6:
                        r4 = zme.SMS;
                        break;
                    case 7:
                        r4 = zme.TEXT;
                        break;
                    case 8:
                        r4 = zme.URL;
                        break;
                    case 9:
                        r4 = zme.WIFI;
                        break;
                    case 10:
                        r4 = zme.GEO;
                        break;
                    case 11:
                        r4 = zme.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = zme.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = zme.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
