package defpackage;
public final class f5h {
    public static final f5h b = new f5h((byte) 0);
    public static final f5h c = new f5h((byte) 1);
    public static final f5h d = new f5h((byte) 2);
    public static final f5h e = new f5h((byte) 3);
    public static final f5h f = new f5h((byte) 4);
    public static final f5h g = new f5h((byte) 5);
    public static final f5h h = new f5h((byte) 6);
    public static final f5h i = new f5h((byte) 7);
    public final byte a;

    public f5h(byte b2) {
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
                                r4 = h3h.REASON_INVALID;
                            }
                        } else {
                            r4 = h3h.REASON_UPGRADE;
                        }
                    } else {
                        r4 = h3h.REASON_MISSING;
                    }
                } else {
                    r4 = h3h.REASON_UNKNOWN;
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
                                r4 = j3h.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = j3h.RESULT_FAIL;
                        }
                    } else {
                        r4 = j3h.RESULT_SUCCESS;
                    }
                } else {
                    r4 = j3h.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = m3h.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = m3h.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = m3h.CLASSIFICATION_UNKNOWN;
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
                                r4 = n3h.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = n3h.LANDMARK_ALL;
                        }
                    } else {
                        r4 = n3h.LANDMARK_NONE;
                    }
                } else {
                    r4 = n3h.LANDMARK_UNKNOWN;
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
                                r4 = o3h.MODE_SELFIE;
                            }
                        } else {
                            r4 = o3h.MODE_FAST;
                        }
                    } else {
                        r4 = o3h.MODE_ACCURATE;
                    }
                } else {
                    r4 = o3h.MODE_UNKNOWN;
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
                                r4 = t3h.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = t3h.FORMAT_RGB8;
                        }
                    } else {
                        r4 = t3h.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = t3h.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = beh.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = beh.CODE_128;
                        break;
                    case 2:
                        r4 = beh.CODE_39;
                        break;
                    case 3:
                        r4 = beh.CODE_93;
                        break;
                    case 4:
                        r4 = beh.CODABAR;
                        break;
                    case 5:
                        r4 = beh.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = beh.EAN_13;
                        break;
                    case 7:
                        r4 = beh.EAN_8;
                        break;
                    case 8:
                        r4 = beh.ITF;
                        break;
                    case 9:
                        r4 = beh.QR_CODE;
                        break;
                    case 10:
                        r4 = beh.UPC_A;
                        break;
                    case 11:
                        r4 = beh.UPC_E;
                        break;
                    case 12:
                        r4 = beh.PDF417;
                        break;
                    case 13:
                        r4 = beh.AZTEC;
                        break;
                    case 14:
                        r4 = beh.DATABAR;
                        break;
                    case 16:
                        r4 = beh.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = seh.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = seh.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = seh.EMAIL;
                        break;
                    case 3:
                        r4 = seh.ISBN;
                        break;
                    case 4:
                        r4 = seh.PHONE;
                        break;
                    case 5:
                        r4 = seh.PRODUCT;
                        break;
                    case 6:
                        r4 = seh.SMS;
                        break;
                    case 7:
                        r4 = seh.TEXT;
                        break;
                    case 8:
                        r4 = seh.URL;
                        break;
                    case 9:
                        r4 = seh.WIFI;
                        break;
                    case 10:
                        r4 = seh.GEO;
                        break;
                    case 11:
                        r4 = seh.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = seh.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = seh.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
