package defpackage;
public final class ngh {
    public static final ngh b = new ngh((byte) 0);
    public static final ngh c = new ngh((byte) 1);
    public static final ngh d = new ngh((byte) 2);
    public static final ngh e = new ngh((byte) 3);
    public static final ngh f = new ngh((byte) 4);
    public static final ngh g = new ngh((byte) 5);
    public static final ngh h = new ngh((byte) 6);
    public static final ngh i = new ngh((byte) 7);
    public final byte a;

    public ngh(byte b2) {
        this.a = b2;
    }

    public final boolean a(int i2) {
        k1i k1iVar = null;
        switch (this.a) {
            case 0:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                k1iVar = peh.REASON_INVALID;
                            }
                        } else {
                            k1iVar = peh.REASON_UPGRADE;
                        }
                    } else {
                        k1iVar = peh.REASON_MISSING;
                    }
                } else {
                    k1iVar = peh.REASON_UNKNOWN;
                }
                if (k1iVar == null) {
                    return false;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                k1iVar = reh.RESULT_SKIPPED;
                            }
                        } else {
                            k1iVar = reh.RESULT_FAIL;
                        }
                    } else {
                        k1iVar = reh.RESULT_SUCCESS;
                    }
                } else {
                    k1iVar = reh.RESULT_UNKNOWN;
                }
                if (k1iVar == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            k1iVar = ueh.CLASSIFICATION_ALL;
                        }
                    } else {
                        k1iVar = ueh.CLASSIFICATION_NONE;
                    }
                } else {
                    k1iVar = ueh.CLASSIFICATION_UNKNOWN;
                }
                if (k1iVar == null) {
                    return false;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                k1iVar = veh.LANDMARK_CONTOUR;
                            }
                        } else {
                            k1iVar = veh.LANDMARK_ALL;
                        }
                    } else {
                        k1iVar = veh.LANDMARK_NONE;
                    }
                } else {
                    k1iVar = veh.LANDMARK_UNKNOWN;
                }
                if (k1iVar == null) {
                    return false;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                k1iVar = weh.MODE_SELFIE;
                            }
                        } else {
                            k1iVar = weh.MODE_FAST;
                        }
                    } else {
                        k1iVar = weh.MODE_ACCURATE;
                    }
                } else {
                    k1iVar = weh.MODE_UNKNOWN;
                }
                if (k1iVar == null) {
                    return false;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                k1iVar = bfh.FORMAT_MONOCHROME;
                            }
                        } else {
                            k1iVar = bfh.FORMAT_RGB8;
                        }
                    } else {
                        k1iVar = bfh.FORMAT_LUMINANCE;
                    }
                } else {
                    k1iVar = bfh.FORMAT_UNKNOWN;
                }
                if (k1iVar == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        k1iVar = jph.UNRECOGNIZED;
                        break;
                    case 1:
                        k1iVar = jph.CODE_128;
                        break;
                    case 2:
                        k1iVar = jph.CODE_39;
                        break;
                    case 3:
                        k1iVar = jph.CODE_93;
                        break;
                    case 4:
                        k1iVar = jph.CODABAR;
                        break;
                    case 5:
                        k1iVar = jph.DATA_MATRIX;
                        break;
                    case 6:
                        k1iVar = jph.EAN_13;
                        break;
                    case 7:
                        k1iVar = jph.EAN_8;
                        break;
                    case 8:
                        k1iVar = jph.ITF;
                        break;
                    case 9:
                        k1iVar = jph.QR_CODE;
                        break;
                    case 10:
                        k1iVar = jph.UPC_A;
                        break;
                    case 11:
                        k1iVar = jph.UPC_E;
                        break;
                    case 12:
                        k1iVar = jph.PDF417;
                        break;
                    case 13:
                        k1iVar = jph.AZTEC;
                        break;
                    case 14:
                        k1iVar = jph.DATABAR;
                        break;
                    case 16:
                        k1iVar = jph.TEZ_CODE;
                        break;
                }
                if (k1iVar == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        k1iVar = aqh.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        k1iVar = aqh.CONTACT_INFO;
                        break;
                    case 2:
                        k1iVar = aqh.EMAIL;
                        break;
                    case 3:
                        k1iVar = aqh.ISBN;
                        break;
                    case 4:
                        k1iVar = aqh.PHONE;
                        break;
                    case 5:
                        k1iVar = aqh.PRODUCT;
                        break;
                    case 6:
                        k1iVar = aqh.SMS;
                        break;
                    case 7:
                        k1iVar = aqh.TEXT;
                        break;
                    case 8:
                        k1iVar = aqh.URL;
                        break;
                    case 9:
                        k1iVar = aqh.WIFI;
                        break;
                    case 10:
                        k1iVar = aqh.GEO;
                        break;
                    case 11:
                        k1iVar = aqh.CALENDAR_EVENT;
                        break;
                    case 12:
                        k1iVar = aqh.DRIVER_LICENSE;
                        break;
                    case 13:
                        k1iVar = aqh.BOARDING_PASS;
                        break;
                }
                if (k1iVar == null) {
                    return false;
                }
                return true;
        }
    }
}
