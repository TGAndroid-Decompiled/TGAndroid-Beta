package defpackage;
public final class hde {
    public static final hde b = new hde((byte) 0);
    public static final hde c = new hde((byte) 1);
    public static final hde d = new hde((byte) 2);
    public static final hde e = new hde((byte) 3);
    public static final hde f = new hde((byte) 4);
    public static final hde g = new hde((byte) 5);
    public static final hde h = new hde((byte) 6);
    public static final hde i = new hde((byte) 7);
    public final byte a;

    public hde(byte b2) {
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
                                r4 = jbe.REASON_INVALID;
                            }
                        } else {
                            r4 = jbe.REASON_UPGRADE;
                        }
                    } else {
                        r4 = jbe.REASON_MISSING;
                    }
                } else {
                    r4 = jbe.REASON_UNKNOWN;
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
                                r4 = lbe.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = lbe.RESULT_FAIL;
                        }
                    } else {
                        r4 = lbe.RESULT_SUCCESS;
                    }
                } else {
                    r4 = lbe.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = obe.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = obe.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = obe.CLASSIFICATION_UNKNOWN;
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
                                r4 = pbe.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = pbe.LANDMARK_ALL;
                        }
                    } else {
                        r4 = pbe.LANDMARK_NONE;
                    }
                } else {
                    r4 = pbe.LANDMARK_UNKNOWN;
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
                                r4 = qbe.MODE_SELFIE;
                            }
                        } else {
                            r4 = qbe.MODE_FAST;
                        }
                    } else {
                        r4 = qbe.MODE_ACCURATE;
                    }
                } else {
                    r4 = qbe.MODE_UNKNOWN;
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
                                r4 = vbe.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = vbe.FORMAT_RGB8;
                        }
                    } else {
                        r4 = vbe.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = vbe.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = fme.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = fme.CODE_128;
                        break;
                    case 2:
                        r4 = fme.CODE_39;
                        break;
                    case 3:
                        r4 = fme.CODE_93;
                        break;
                    case 4:
                        r4 = fme.CODABAR;
                        break;
                    case 5:
                        r4 = fme.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = fme.EAN_13;
                        break;
                    case 7:
                        r4 = fme.EAN_8;
                        break;
                    case 8:
                        r4 = fme.ITF;
                        break;
                    case 9:
                        r4 = fme.QR_CODE;
                        break;
                    case 10:
                        r4 = fme.UPC_A;
                        break;
                    case 11:
                        r4 = fme.UPC_E;
                        break;
                    case 12:
                        r4 = fme.PDF417;
                        break;
                    case 13:
                        r4 = fme.AZTEC;
                        break;
                    case 14:
                        r4 = fme.DATABAR;
                        break;
                    case 16:
                        r4 = fme.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = wme.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = wme.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = wme.EMAIL;
                        break;
                    case 3:
                        r4 = wme.ISBN;
                        break;
                    case 4:
                        r4 = wme.PHONE;
                        break;
                    case 5:
                        r4 = wme.PRODUCT;
                        break;
                    case 6:
                        r4 = wme.SMS;
                        break;
                    case 7:
                        r4 = wme.TEXT;
                        break;
                    case 8:
                        r4 = wme.URL;
                        break;
                    case 9:
                        r4 = wme.WIFI;
                        break;
                    case 10:
                        r4 = wme.GEO;
                        break;
                    case 11:
                        r4 = wme.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = wme.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = wme.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
