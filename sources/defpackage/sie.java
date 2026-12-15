package defpackage;
public final class sie {
    public static final sie b = new sie((byte) 0);
    public static final sie c = new sie((byte) 1);
    public static final sie d = new sie((byte) 2);
    public static final sie e = new sie((byte) 3);
    public static final sie f = new sie((byte) 4);
    public static final sie g = new sie((byte) 5);
    public static final sie h = new sie((byte) 6);
    public static final sie i = new sie((byte) 7);
    public final byte a;

    public sie(byte b2) {
        this.a = b2;
    }

    public final boolean a(int i2) {
        r3f r3fVar = null;
        switch (this.a) {
            case 0:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r3fVar = uge.REASON_INVALID;
                            }
                        } else {
                            r3fVar = uge.REASON_UPGRADE;
                        }
                    } else {
                        r3fVar = uge.REASON_MISSING;
                    }
                } else {
                    r3fVar = uge.REASON_UNKNOWN;
                }
                if (r3fVar == null) {
                    return false;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r3fVar = wge.RESULT_SKIPPED;
                            }
                        } else {
                            r3fVar = wge.RESULT_FAIL;
                        }
                    } else {
                        r3fVar = wge.RESULT_SUCCESS;
                    }
                } else {
                    r3fVar = wge.RESULT_UNKNOWN;
                }
                if (r3fVar == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r3fVar = zge.CLASSIFICATION_ALL;
                        }
                    } else {
                        r3fVar = zge.CLASSIFICATION_NONE;
                    }
                } else {
                    r3fVar = zge.CLASSIFICATION_UNKNOWN;
                }
                if (r3fVar == null) {
                    return false;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r3fVar = ahe.LANDMARK_CONTOUR;
                            }
                        } else {
                            r3fVar = ahe.LANDMARK_ALL;
                        }
                    } else {
                        r3fVar = ahe.LANDMARK_NONE;
                    }
                } else {
                    r3fVar = ahe.LANDMARK_UNKNOWN;
                }
                if (r3fVar == null) {
                    return false;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r3fVar = bhe.MODE_SELFIE;
                            }
                        } else {
                            r3fVar = bhe.MODE_FAST;
                        }
                    } else {
                        r3fVar = bhe.MODE_ACCURATE;
                    }
                } else {
                    r3fVar = bhe.MODE_UNKNOWN;
                }
                if (r3fVar == null) {
                    return false;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                r3fVar = ghe.FORMAT_MONOCHROME;
                            }
                        } else {
                            r3fVar = ghe.FORMAT_RGB8;
                        }
                    } else {
                        r3fVar = ghe.FORMAT_LUMINANCE;
                    }
                } else {
                    r3fVar = ghe.FORMAT_UNKNOWN;
                }
                if (r3fVar == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r3fVar = qre.UNRECOGNIZED;
                        break;
                    case 1:
                        r3fVar = qre.CODE_128;
                        break;
                    case 2:
                        r3fVar = qre.CODE_39;
                        break;
                    case 3:
                        r3fVar = qre.CODE_93;
                        break;
                    case 4:
                        r3fVar = qre.CODABAR;
                        break;
                    case 5:
                        r3fVar = qre.DATA_MATRIX;
                        break;
                    case 6:
                        r3fVar = qre.EAN_13;
                        break;
                    case 7:
                        r3fVar = qre.EAN_8;
                        break;
                    case 8:
                        r3fVar = qre.ITF;
                        break;
                    case 9:
                        r3fVar = qre.QR_CODE;
                        break;
                    case 10:
                        r3fVar = qre.UPC_A;
                        break;
                    case 11:
                        r3fVar = qre.UPC_E;
                        break;
                    case 12:
                        r3fVar = qre.PDF417;
                        break;
                    case 13:
                        r3fVar = qre.AZTEC;
                        break;
                    case 14:
                        r3fVar = qre.DATABAR;
                        break;
                    case 16:
                        r3fVar = qre.TEZ_CODE;
                        break;
                }
                if (r3fVar == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r3fVar = hse.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r3fVar = hse.CONTACT_INFO;
                        break;
                    case 2:
                        r3fVar = hse.EMAIL;
                        break;
                    case 3:
                        r3fVar = hse.ISBN;
                        break;
                    case 4:
                        r3fVar = hse.PHONE;
                        break;
                    case 5:
                        r3fVar = hse.PRODUCT;
                        break;
                    case 6:
                        r3fVar = hse.SMS;
                        break;
                    case 7:
                        r3fVar = hse.TEXT;
                        break;
                    case 8:
                        r3fVar = hse.URL;
                        break;
                    case 9:
                        r3fVar = hse.WIFI;
                        break;
                    case 10:
                        r3fVar = hse.GEO;
                        break;
                    case 11:
                        r3fVar = hse.CALENDAR_EVENT;
                        break;
                    case 12:
                        r3fVar = hse.DRIVER_LICENSE;
                        break;
                    case 13:
                        r3fVar = hse.BOARDING_PASS;
                        break;
                }
                if (r3fVar == null) {
                    return false;
                }
                return true;
        }
    }
}
