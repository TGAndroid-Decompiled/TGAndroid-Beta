package defpackage;
public final class rve {
    public static final rve b = new rve((byte) 0);
    public static final rve c = new rve((byte) 1);
    public static final rve d = new rve((byte) 2);
    public static final rve e = new rve((byte) 3);
    public static final rve f = new rve((byte) 4);
    public static final rve g = new rve((byte) 5);
    public static final rve h = new rve((byte) 6);
    public static final rve i = new rve((byte) 7);
    public final byte a;

    public rve(byte b2) {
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
                                r4 = tte.REASON_INVALID;
                            }
                        } else {
                            r4 = tte.REASON_UPGRADE;
                        }
                    } else {
                        r4 = tte.REASON_MISSING;
                    }
                } else {
                    r4 = tte.REASON_UNKNOWN;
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
                                r4 = vte.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = vte.RESULT_FAIL;
                        }
                    } else {
                        r4 = vte.RESULT_SUCCESS;
                    }
                } else {
                    r4 = vte.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = yte.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = yte.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = yte.CLASSIFICATION_UNKNOWN;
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
                                r4 = zte.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = zte.LANDMARK_ALL;
                        }
                    } else {
                        r4 = zte.LANDMARK_NONE;
                    }
                } else {
                    r4 = zte.LANDMARK_UNKNOWN;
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
                                r4 = aue.MODE_SELFIE;
                            }
                        } else {
                            r4 = aue.MODE_FAST;
                        }
                    } else {
                        r4 = aue.MODE_ACCURATE;
                    }
                } else {
                    r4 = aue.MODE_UNKNOWN;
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
                                r4 = fue.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = fue.FORMAT_RGB8;
                        }
                    } else {
                        r4 = fue.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = fue.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = o4f.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = o4f.CODE_128;
                        break;
                    case 2:
                        r4 = o4f.CODE_39;
                        break;
                    case 3:
                        r4 = o4f.CODE_93;
                        break;
                    case 4:
                        r4 = o4f.CODABAR;
                        break;
                    case 5:
                        r4 = o4f.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = o4f.EAN_13;
                        break;
                    case 7:
                        r4 = o4f.EAN_8;
                        break;
                    case 8:
                        r4 = o4f.ITF;
                        break;
                    case 9:
                        r4 = o4f.QR_CODE;
                        break;
                    case 10:
                        r4 = o4f.UPC_A;
                        break;
                    case 11:
                        r4 = o4f.UPC_E;
                        break;
                    case 12:
                        r4 = o4f.PDF417;
                        break;
                    case 13:
                        r4 = o4f.AZTEC;
                        break;
                    case 14:
                        r4 = o4f.DATABAR;
                        break;
                    case 16:
                        r4 = o4f.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = f5f.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = f5f.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = f5f.EMAIL;
                        break;
                    case 3:
                        r4 = f5f.ISBN;
                        break;
                    case 4:
                        r4 = f5f.PHONE;
                        break;
                    case 5:
                        r4 = f5f.PRODUCT;
                        break;
                    case 6:
                        r4 = f5f.SMS;
                        break;
                    case 7:
                        r4 = f5f.TEXT;
                        break;
                    case 8:
                        r4 = f5f.URL;
                        break;
                    case 9:
                        r4 = f5f.WIFI;
                        break;
                    case 10:
                        r4 = f5f.GEO;
                        break;
                    case 11:
                        r4 = f5f.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = f5f.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = f5f.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
