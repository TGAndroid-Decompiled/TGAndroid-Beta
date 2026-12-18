package defpackage;
public final class cte {
    public static final cte b = new cte((byte) 0);
    public static final cte c = new cte((byte) 1);
    public static final cte d = new cte((byte) 2);
    public static final cte e = new cte((byte) 3);
    public static final cte f = new cte((byte) 4);
    public static final cte g = new cte((byte) 5);
    public static final cte h = new cte((byte) 6);
    public static final cte i = new cte((byte) 7);
    public final byte a;

    public cte(byte b2) {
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
                                r4 = ere.REASON_INVALID;
                            }
                        } else {
                            r4 = ere.REASON_UPGRADE;
                        }
                    } else {
                        r4 = ere.REASON_MISSING;
                    }
                } else {
                    r4 = ere.REASON_UNKNOWN;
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
                                r4 = gre.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = gre.RESULT_FAIL;
                        }
                    } else {
                        r4 = gre.RESULT_SUCCESS;
                    }
                } else {
                    r4 = gre.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = jre.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = jre.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = jre.CLASSIFICATION_UNKNOWN;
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
                                r4 = kre.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = kre.LANDMARK_ALL;
                        }
                    } else {
                        r4 = kre.LANDMARK_NONE;
                    }
                } else {
                    r4 = kre.LANDMARK_UNKNOWN;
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
                                r4 = lre.MODE_SELFIE;
                            }
                        } else {
                            r4 = lre.MODE_FAST;
                        }
                    } else {
                        r4 = lre.MODE_ACCURATE;
                    }
                } else {
                    r4 = lre.MODE_UNKNOWN;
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
                                r4 = qre.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = qre.FORMAT_RGB8;
                        }
                    } else {
                        r4 = qre.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = qre.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = a2f.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = a2f.CODE_128;
                        break;
                    case 2:
                        r4 = a2f.CODE_39;
                        break;
                    case 3:
                        r4 = a2f.CODE_93;
                        break;
                    case 4:
                        r4 = a2f.CODABAR;
                        break;
                    case 5:
                        r4 = a2f.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = a2f.EAN_13;
                        break;
                    case 7:
                        r4 = a2f.EAN_8;
                        break;
                    case 8:
                        r4 = a2f.ITF;
                        break;
                    case 9:
                        r4 = a2f.QR_CODE;
                        break;
                    case 10:
                        r4 = a2f.UPC_A;
                        break;
                    case 11:
                        r4 = a2f.UPC_E;
                        break;
                    case 12:
                        r4 = a2f.PDF417;
                        break;
                    case 13:
                        r4 = a2f.AZTEC;
                        break;
                    case 14:
                        r4 = a2f.DATABAR;
                        break;
                    case 16:
                        r4 = a2f.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = s2f.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = s2f.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = s2f.EMAIL;
                        break;
                    case 3:
                        r4 = s2f.ISBN;
                        break;
                    case 4:
                        r4 = s2f.PHONE;
                        break;
                    case 5:
                        r4 = s2f.PRODUCT;
                        break;
                    case 6:
                        r4 = s2f.SMS;
                        break;
                    case 7:
                        r4 = s2f.TEXT;
                        break;
                    case 8:
                        r4 = s2f.URL;
                        break;
                    case 9:
                        r4 = s2f.WIFI;
                        break;
                    case 10:
                        r4 = s2f.GEO;
                        break;
                    case 11:
                        r4 = s2f.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = s2f.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = s2f.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
