package defpackage;
public final class qge {
    public static final qge b = new qge((byte) 0);
    public static final qge c = new qge((byte) 1);
    public static final qge d = new qge((byte) 2);
    public static final qge e = new qge((byte) 3);
    public static final qge f = new qge((byte) 4);
    public static final qge g = new qge((byte) 5);
    public static final qge h = new qge((byte) 6);
    public static final qge i = new qge((byte) 7);
    public final byte a;

    public qge(byte b2) {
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
                                r4 = see.REASON_INVALID;
                            }
                        } else {
                            r4 = see.REASON_UPGRADE;
                        }
                    } else {
                        r4 = see.REASON_MISSING;
                    }
                } else {
                    r4 = see.REASON_UNKNOWN;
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
                                r4 = uee.RESULT_SKIPPED;
                            }
                        } else {
                            r4 = uee.RESULT_FAIL;
                        }
                    } else {
                        r4 = uee.RESULT_SUCCESS;
                    }
                } else {
                    r4 = uee.RESULT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            r4 = xee.CLASSIFICATION_ALL;
                        }
                    } else {
                        r4 = xee.CLASSIFICATION_NONE;
                    }
                } else {
                    r4 = xee.CLASSIFICATION_UNKNOWN;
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
                                r4 = yee.LANDMARK_CONTOUR;
                            }
                        } else {
                            r4 = yee.LANDMARK_ALL;
                        }
                    } else {
                        r4 = yee.LANDMARK_NONE;
                    }
                } else {
                    r4 = yee.LANDMARK_UNKNOWN;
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
                                r4 = zee.MODE_SELFIE;
                            }
                        } else {
                            r4 = zee.MODE_FAST;
                        }
                    } else {
                        r4 = zee.MODE_ACCURATE;
                    }
                } else {
                    r4 = zee.MODE_UNKNOWN;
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
                                r4 = efe.FORMAT_MONOCHROME;
                            }
                        } else {
                            r4 = efe.FORMAT_RGB8;
                        }
                    } else {
                        r4 = efe.FORMAT_LUMINANCE;
                    }
                } else {
                    r4 = efe.FORMAT_UNKNOWN;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = npe.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = npe.CODE_128;
                        break;
                    case 2:
                        r4 = npe.CODE_39;
                        break;
                    case 3:
                        r4 = npe.CODE_93;
                        break;
                    case 4:
                        r4 = npe.CODABAR;
                        break;
                    case 5:
                        r4 = npe.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = npe.EAN_13;
                        break;
                    case 7:
                        r4 = npe.EAN_8;
                        break;
                    case 8:
                        r4 = npe.ITF;
                        break;
                    case 9:
                        r4 = npe.QR_CODE;
                        break;
                    case 10:
                        r4 = npe.UPC_A;
                        break;
                    case 11:
                        r4 = npe.UPC_E;
                        break;
                    case 12:
                        r4 = npe.PDF417;
                        break;
                    case 13:
                        r4 = npe.AZTEC;
                        break;
                    case 14:
                        r4 = npe.DATABAR;
                        break;
                    case 16:
                        r4 = npe.TEZ_CODE;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
            default:
                switch (i2) {
                    case 0:
                        r4 = eqe.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = eqe.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = eqe.EMAIL;
                        break;
                    case 3:
                        r4 = eqe.ISBN;
                        break;
                    case 4:
                        r4 = eqe.PHONE;
                        break;
                    case 5:
                        r4 = eqe.PRODUCT;
                        break;
                    case 6:
                        r4 = eqe.SMS;
                        break;
                    case 7:
                        r4 = eqe.TEXT;
                        break;
                    case 8:
                        r4 = eqe.URL;
                        break;
                    case 9:
                        r4 = eqe.WIFI;
                        break;
                    case 10:
                        r4 = eqe.GEO;
                        break;
                    case 11:
                        r4 = eqe.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = eqe.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = eqe.BOARDING_PASS;
                        break;
                }
                if (r4 == null) {
                    return false;
                }
                return true;
        }
    }
}
