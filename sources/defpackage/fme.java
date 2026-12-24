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
        d7f d7fVar = null;
        switch (this.a) {
            case 0:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                d7fVar = hke.REASON_INVALID;
                            }
                        } else {
                            d7fVar = hke.REASON_UPGRADE;
                        }
                    } else {
                        d7fVar = hke.REASON_MISSING;
                    }
                } else {
                    d7fVar = hke.REASON_UNKNOWN;
                }
                if (d7fVar == null) {
                    return false;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                d7fVar = jke.RESULT_SKIPPED;
                            }
                        } else {
                            d7fVar = jke.RESULT_FAIL;
                        }
                    } else {
                        d7fVar = jke.RESULT_SUCCESS;
                    }
                } else {
                    d7fVar = jke.RESULT_UNKNOWN;
                }
                if (d7fVar == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            d7fVar = mke.CLASSIFICATION_ALL;
                        }
                    } else {
                        d7fVar = mke.CLASSIFICATION_NONE;
                    }
                } else {
                    d7fVar = mke.CLASSIFICATION_UNKNOWN;
                }
                if (d7fVar == null) {
                    return false;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                d7fVar = nke.LANDMARK_CONTOUR;
                            }
                        } else {
                            d7fVar = nke.LANDMARK_ALL;
                        }
                    } else {
                        d7fVar = nke.LANDMARK_NONE;
                    }
                } else {
                    d7fVar = nke.LANDMARK_UNKNOWN;
                }
                if (d7fVar == null) {
                    return false;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                d7fVar = oke.MODE_SELFIE;
                            }
                        } else {
                            d7fVar = oke.MODE_FAST;
                        }
                    } else {
                        d7fVar = oke.MODE_ACCURATE;
                    }
                } else {
                    d7fVar = oke.MODE_UNKNOWN;
                }
                if (d7fVar == null) {
                    return false;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                d7fVar = tke.FORMAT_MONOCHROME;
                            }
                        } else {
                            d7fVar = tke.FORMAT_RGB8;
                        }
                    } else {
                        d7fVar = tke.FORMAT_LUMINANCE;
                    }
                } else {
                    d7fVar = tke.FORMAT_UNKNOWN;
                }
                if (d7fVar == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        d7fVar = cve.UNRECOGNIZED;
                        break;
                    case 1:
                        d7fVar = cve.CODE_128;
                        break;
                    case 2:
                        d7fVar = cve.CODE_39;
                        break;
                    case 3:
                        d7fVar = cve.CODE_93;
                        break;
                    case 4:
                        d7fVar = cve.CODABAR;
                        break;
                    case 5:
                        d7fVar = cve.DATA_MATRIX;
                        break;
                    case 6:
                        d7fVar = cve.EAN_13;
                        break;
                    case 7:
                        d7fVar = cve.EAN_8;
                        break;
                    case 8:
                        d7fVar = cve.ITF;
                        break;
                    case 9:
                        d7fVar = cve.QR_CODE;
                        break;
                    case 10:
                        d7fVar = cve.UPC_A;
                        break;
                    case 11:
                        d7fVar = cve.UPC_E;
                        break;
                    case 12:
                        d7fVar = cve.PDF417;
                        break;
                    case 13:
                        d7fVar = cve.AZTEC;
                        break;
                    case 14:
                        d7fVar = cve.DATABAR;
                        break;
                    case 16:
                        d7fVar = cve.TEZ_CODE;
                        break;
                }
                if (d7fVar == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        d7fVar = tve.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        d7fVar = tve.CONTACT_INFO;
                        break;
                    case 2:
                        d7fVar = tve.EMAIL;
                        break;
                    case 3:
                        d7fVar = tve.ISBN;
                        break;
                    case 4:
                        d7fVar = tve.PHONE;
                        break;
                    case 5:
                        d7fVar = tve.PRODUCT;
                        break;
                    case 6:
                        d7fVar = tve.SMS;
                        break;
                    case 7:
                        d7fVar = tve.TEXT;
                        break;
                    case 8:
                        d7fVar = tve.URL;
                        break;
                    case 9:
                        d7fVar = tve.WIFI;
                        break;
                    case 10:
                        d7fVar = tve.GEO;
                        break;
                    case 11:
                        d7fVar = tve.CALENDAR_EVENT;
                        break;
                    case 12:
                        d7fVar = tve.DRIVER_LICENSE;
                        break;
                    case 13:
                        d7fVar = tve.BOARDING_PASS;
                        break;
                }
                if (d7fVar == null) {
                    return false;
                }
                return true;
        }
    }
}
