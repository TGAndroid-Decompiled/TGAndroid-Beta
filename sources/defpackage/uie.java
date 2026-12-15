package defpackage;
public final class uie {
    public static final uie b = new uie((byte) 0);
    public static final uie c = new uie((byte) 1);
    public static final uie d = new uie((byte) 2);
    public static final uie e = new uie((byte) 3);
    public static final uie f = new uie((byte) 4);
    public static final uie g = new uie((byte) 5);
    public static final uie h = new uie((byte) 6);
    public static final uie i = new uie((byte) 7);
    public final byte a;

    public uie(byte b2) {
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
                                r4 = wge.REASON_INVALID;
                            }
                        } else {
                            r4 = wge.REASON_UPGRADE;
                        }
                    } else {
                        r4 = wge.REASON_MISSING;
                    }
                } else {
                    r4 = wge.REASON_UNKNOWN;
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
                                r4 = yge.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = yge.RESULT_FAIL;
                        }
                    } else {
                        r4 = yge.RESULT_SUCCESS;
                    }
                } else {
                    r4 = yge.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = bhe.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = bhe.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = bhe.CLASSIFICATION_UNKNOWN;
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
                                r4 = che.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = che.LANDMARK_ALL;
                        }
                    } else {
                        r4 = che.LANDMARK_NONE;
                    }
                } else {
                    r4 = che.LANDMARK_UNKNOWN;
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
                                r4 = dhe.MODE_SELFIE;
                            }
                        } else {
                            r4 = dhe.MODE_FAST;
                        }
                    } else {
                        r4 = dhe.MODE_ACCURATE;
                    }
                } else {
                    r4 = dhe.MODE_UNKNOWN;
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
                                r4 = ihe.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = ihe.FORMAT_RGB8;
                        }
                    } else {
                        r4 = ihe.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = ihe.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = sre.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = sre.CODE_128;
                        break;
                    case 2:
                        r4 = sre.CODE_39;
                        break;
                    case 3:
                        r4 = sre.CODE_93;
                        break;
                    case 4:
                        r4 = sre.CODABAR;
                        break;
                    case 5:
                        r4 = sre.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = sre.EAN_13;
                        break;
                    case 7:
                        r4 = sre.EAN_8;
                        break;
                    case 8:
                        r4 = sre.ITF;
                        break;
                    case 9:
                        r4 = sre.QR_CODE;
                        break;
                    case 10:
                        r4 = sre.UPC_A;
                        break;
                    case 11:
                        r4 = sre.UPC_E;
                        break;
                    case 12:
                        r4 = sre.PDF417;
                        break;
                    case 13:
                        r4 = sre.AZTEC;
                        break;
                    case 14:
                        r4 = sre.DATABAR;
                        break;
                    case 16:
                        r4 = sre.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = jse.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = jse.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = jse.EMAIL;
                        break;
                    case 3:
                        r4 = jse.ISBN;
                        break;
                    case 4:
                        r4 = jse.PHONE;
                        break;
                    case 5:
                        r4 = jse.PRODUCT;
                        break;
                    case 6:
                        r4 = jse.SMS;
                        break;
                    case 7:
                        r4 = jse.TEXT;
                        break;
                    case 8:
                        r4 = jse.URL;
                        break;
                    case 9:
                        r4 = jse.WIFI;
                        break;
                    case 10:
                        r4 = jse.GEO;
                        break;
                    case 11:
                        r4 = jse.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = jse.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = jse.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
