package defpackage;
public final class fme {
    public static final fme b = new fme((byte) 0);
    public static final fme c = new fme((byte) 1);
    public static final fme d = new fme((byte) 2);
    public static final fme e = new fme((byte) 3);
    public static final fme f = new fme((byte) 4);
    public static final fme g = new fme((byte) 5);
    public static final fme h = new fme((byte) 6);
    public static final fme i = new fme((byte) 7);
    public final byte a;

    public fme(byte b2) {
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
                                r4 = hke.REASON_INVALID;
                            }
                        } else {
                            r4 = hke.REASON_UPGRADE;
                        }
                    } else {
                        r4 = hke.REASON_MISSING;
                    }
                } else {
                    r4 = hke.REASON_UNKNOWN;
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
                                r4 = jke.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = jke.RESULT_FAIL;
                        }
                    } else {
                        r4 = jke.RESULT_SUCCESS;
                    }
                } else {
                    r4 = jke.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = mke.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = mke.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = mke.CLASSIFICATION_UNKNOWN;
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
                                r4 = nke.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = nke.LANDMARK_ALL;
                        }
                    } else {
                        r4 = nke.LANDMARK_NONE;
                    }
                } else {
                    r4 = nke.LANDMARK_UNKNOWN;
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
                                r4 = oke.MODE_SELFIE;
                            }
                        } else {
                            r4 = oke.MODE_FAST;
                        }
                    } else {
                        r4 = oke.MODE_ACCURATE;
                    }
                } else {
                    r4 = oke.MODE_UNKNOWN;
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
                                r4 = tke.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = tke.FORMAT_RGB8;
                        }
                    } else {
                        r4 = tke.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = tke.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = cve.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = cve.CODE_128;
                        break;
                    case 2:
                        r4 = cve.CODE_39;
                        break;
                    case 3:
                        r4 = cve.CODE_93;
                        break;
                    case 4:
                        r4 = cve.CODABAR;
                        break;
                    case 5:
                        r4 = cve.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = cve.EAN_13;
                        break;
                    case 7:
                        r4 = cve.EAN_8;
                        break;
                    case 8:
                        r4 = cve.ITF;
                        break;
                    case 9:
                        r4 = cve.QR_CODE;
                        break;
                    case 10:
                        r4 = cve.UPC_A;
                        break;
                    case 11:
                        r4 = cve.UPC_E;
                        break;
                    case 12:
                        r4 = cve.PDF417;
                        break;
                    case 13:
                        r4 = cve.AZTEC;
                        break;
                    case 14:
                        r4 = cve.DATABAR;
                        break;
                    case 16:
                        r4 = cve.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = tve.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = tve.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = tve.EMAIL;
                        break;
                    case 3:
                        r4 = tve.ISBN;
                        break;
                    case 4:
                        r4 = tve.PHONE;
                        break;
                    case 5:
                        r4 = tve.PRODUCT;
                        break;
                    case 6:
                        r4 = tve.SMS;
                        break;
                    case 7:
                        r4 = tve.TEXT;
                        break;
                    case 8:
                        r4 = tve.URL;
                        break;
                    case 9:
                        r4 = tve.WIFI;
                        break;
                    case 10:
                        r4 = tve.GEO;
                        break;
                    case 11:
                        r4 = tve.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = tve.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = tve.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
