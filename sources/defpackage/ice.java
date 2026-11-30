package defpackage;
public final class ice {
    public static final ice b = new ice((byte) 0);
    public static final ice c = new ice((byte) 1);
    public static final ice d = new ice((byte) 2);
    public static final ice e = new ice((byte) 3);
    public static final ice f = new ice((byte) 4);
    public static final ice g = new ice((byte) 5);
    public static final ice h = new ice((byte) 6);
    public static final ice i = new ice((byte) 7);
    public final byte a;

    public ice(byte b2) {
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
                                r4 = kae.REASON_INVALID;
                            }
                        } else {
                            r4 = kae.REASON_UPGRADE;
                        }
                    } else {
                        r4 = kae.REASON_MISSING;
                    }
                } else {
                    r4 = kae.REASON_UNKNOWN;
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
                                r4 = mae.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = mae.RESULT_FAIL;
                        }
                    } else {
                        r4 = mae.RESULT_SUCCESS;
                    }
                } else {
                    r4 = mae.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = pae.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = pae.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = pae.CLASSIFICATION_UNKNOWN;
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
                                r4 = qae.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = qae.LANDMARK_ALL;
                        }
                    } else {
                        r4 = qae.LANDMARK_NONE;
                    }
                } else {
                    r4 = qae.LANDMARK_UNKNOWN;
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
                                r4 = rae.MODE_SELFIE;
                            }
                        } else {
                            r4 = rae.MODE_FAST;
                        }
                    } else {
                        r4 = rae.MODE_ACCURATE;
                    }
                } else {
                    r4 = rae.MODE_UNKNOWN;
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
                                r4 = wae.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = wae.FORMAT_RGB8;
                        }
                    } else {
                        r4 = wae.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = wae.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = gle.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = gle.CODE_128;
                        break;
                    case 2:
                        r4 = gle.CODE_39;
                        break;
                    case 3:
                        r4 = gle.CODE_93;
                        break;
                    case 4:
                        r4 = gle.CODABAR;
                        break;
                    case 5:
                        r4 = gle.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = gle.EAN_13;
                        break;
                    case 7:
                        r4 = gle.EAN_8;
                        break;
                    case 8:
                        r4 = gle.ITF;
                        break;
                    case 9:
                        r4 = gle.QR_CODE;
                        break;
                    case 10:
                        r4 = gle.UPC_A;
                        break;
                    case 11:
                        r4 = gle.UPC_E;
                        break;
                    case 12:
                        r4 = gle.PDF417;
                        break;
                    case 13:
                        r4 = gle.AZTEC;
                        break;
                    case 14:
                        r4 = gle.DATABAR;
                        break;
                    case 16:
                        r4 = gle.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = xle.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = xle.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = xle.EMAIL;
                        break;
                    case 3:
                        r4 = xle.ISBN;
                        break;
                    case 4:
                        r4 = xle.PHONE;
                        break;
                    case 5:
                        r4 = xle.PRODUCT;
                        break;
                    case 6:
                        r4 = xle.SMS;
                        break;
                    case 7:
                        r4 = xle.TEXT;
                        break;
                    case 8:
                        r4 = xle.URL;
                        break;
                    case 9:
                        r4 = xle.WIFI;
                        break;
                    case 10:
                        r4 = xle.GEO;
                        break;
                    case 11:
                        r4 = xle.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = xle.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = xle.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
