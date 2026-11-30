package defpackage;
public final class oae {
    public static final oae b = new oae((byte) 0);
    public static final oae c = new oae((byte) 1);
    public static final oae d = new oae((byte) 2);
    public static final oae e = new oae((byte) 3);
    public static final oae f = new oae((byte) 4);
    public static final oae g = new oae((byte) 5);
    public static final oae h = new oae((byte) 6);
    public static final oae i = new oae((byte) 7);
    public final byte a;

    public oae(byte b2) {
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
                                r4 = q8e.REASON_INVALID;
                            }
                        } else {
                            r4 = q8e.REASON_UPGRADE;
                        }
                    } else {
                        r4 = q8e.REASON_MISSING;
                    }
                } else {
                    r4 = q8e.REASON_UNKNOWN;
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
                                r4 = s8e.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = s8e.RESULT_FAIL;
                        }
                    } else {
                        r4 = s8e.RESULT_SUCCESS;
                    }
                } else {
                    r4 = s8e.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = v8e.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = v8e.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = v8e.CLASSIFICATION_UNKNOWN;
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
                                r4 = w8e.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = w8e.LANDMARK_ALL;
                        }
                    } else {
                        r4 = w8e.LANDMARK_NONE;
                    }
                } else {
                    r4 = w8e.LANDMARK_UNKNOWN;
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
                                r4 = x8e.MODE_SELFIE;
                            }
                        } else {
                            r4 = x8e.MODE_FAST;
                        }
                    } else {
                        r4 = x8e.MODE_ACCURATE;
                    }
                } else {
                    r4 = x8e.MODE_UNKNOWN;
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
                                r4 = c9e.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = c9e.FORMAT_RGB8;
                        }
                    } else {
                        r4 = c9e.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = c9e.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = nje.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = nje.CODE_128;
                        break;
                    case 2:
                        r4 = nje.CODE_39;
                        break;
                    case 3:
                        r4 = nje.CODE_93;
                        break;
                    case 4:
                        r4 = nje.CODABAR;
                        break;
                    case 5:
                        r4 = nje.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = nje.EAN_13;
                        break;
                    case 7:
                        r4 = nje.EAN_8;
                        break;
                    case 8:
                        r4 = nje.ITF;
                        break;
                    case 9:
                        r4 = nje.QR_CODE;
                        break;
                    case 10:
                        r4 = nje.UPC_A;
                        break;
                    case 11:
                        r4 = nje.UPC_E;
                        break;
                    case 12:
                        r4 = nje.PDF417;
                        break;
                    case 13:
                        r4 = nje.AZTEC;
                        break;
                    case 14:
                        r4 = nje.DATABAR;
                        break;
                    case 16:
                        r4 = nje.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = fke.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = fke.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = fke.EMAIL;
                        break;
                    case 3:
                        r4 = fke.ISBN;
                        break;
                    case 4:
                        r4 = fke.PHONE;
                        break;
                    case 5:
                        r4 = fke.PRODUCT;
                        break;
                    case 6:
                        r4 = fke.SMS;
                        break;
                    case 7:
                        r4 = fke.TEXT;
                        break;
                    case 8:
                        r4 = fke.URL;
                        break;
                    case 9:
                        r4 = fke.WIFI;
                        break;
                    case 10:
                        r4 = fke.GEO;
                        break;
                    case 11:
                        r4 = fke.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = fke.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = fke.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
