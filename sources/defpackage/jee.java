package defpackage;
public final class jee {
    public static final jee b = new jee((byte) 0);
    public static final jee c = new jee((byte) 1);
    public static final jee d = new jee((byte) 2);
    public static final jee e = new jee((byte) 3);
    public static final jee f = new jee((byte) 4);
    public static final jee g = new jee((byte) 5);
    public static final jee h = new jee((byte) 6);
    public static final jee i = new jee((byte) 7);
    public final byte a;

    public jee(byte b2) {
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
                                r4 = lce.REASON_INVALID;
                            }
                        } else {
                            r4 = lce.REASON_UPGRADE;
                        }
                    } else {
                        r4 = lce.REASON_MISSING;
                    }
                } else {
                    r4 = lce.REASON_UNKNOWN;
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
                                r4 = nce.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = nce.RESULT_FAIL;
                        }
                    } else {
                        r4 = nce.RESULT_SUCCESS;
                    }
                } else {
                    r4 = nce.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = qce.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = qce.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = qce.CLASSIFICATION_UNKNOWN;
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
                                r4 = rce.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = rce.LANDMARK_ALL;
                        }
                    } else {
                        r4 = rce.LANDMARK_NONE;
                    }
                } else {
                    r4 = rce.LANDMARK_UNKNOWN;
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
                                r4 = sce.MODE_SELFIE;
                            }
                        } else {
                            r4 = sce.MODE_FAST;
                        }
                    } else {
                        r4 = sce.MODE_ACCURATE;
                    }
                } else {
                    r4 = sce.MODE_UNKNOWN;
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
                                r4 = xce.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = xce.FORMAT_RGB8;
                        }
                    } else {
                        r4 = xce.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = xce.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = hne.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = hne.CODE_128;
                        break;
                    case 2:
                        r4 = hne.CODE_39;
                        break;
                    case 3:
                        r4 = hne.CODE_93;
                        break;
                    case 4:
                        r4 = hne.CODABAR;
                        break;
                    case 5:
                        r4 = hne.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = hne.EAN_13;
                        break;
                    case 7:
                        r4 = hne.EAN_8;
                        break;
                    case 8:
                        r4 = hne.ITF;
                        break;
                    case 9:
                        r4 = hne.QR_CODE;
                        break;
                    case 10:
                        r4 = hne.UPC_A;
                        break;
                    case 11:
                        r4 = hne.UPC_E;
                        break;
                    case 12:
                        r4 = hne.PDF417;
                        break;
                    case 13:
                        r4 = hne.AZTEC;
                        break;
                    case 14:
                        r4 = hne.DATABAR;
                        break;
                    case 16:
                        r4 = hne.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = yne.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = yne.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = yne.EMAIL;
                        break;
                    case 3:
                        r4 = yne.ISBN;
                        break;
                    case 4:
                        r4 = yne.PHONE;
                        break;
                    case 5:
                        r4 = yne.PRODUCT;
                        break;
                    case 6:
                        r4 = yne.SMS;
                        break;
                    case 7:
                        r4 = yne.TEXT;
                        break;
                    case 8:
                        r4 = yne.URL;
                        break;
                    case 9:
                        r4 = yne.WIFI;
                        break;
                    case 10:
                        r4 = yne.GEO;
                        break;
                    case 11:
                        r4 = yne.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = yne.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = yne.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
