package defpackage;
public final class g2e {
    public static final g2e b = new g2e((byte) 0);
    public static final g2e c = new g2e((byte) 1);
    public static final g2e d = new g2e((byte) 2);
    public static final g2e e = new g2e((byte) 3);
    public static final g2e f = new g2e((byte) 4);
    public static final g2e g = new g2e((byte) 5);
    public static final g2e h = new g2e((byte) 6);
    public static final g2e i = new g2e((byte) 7);
    public final byte a;

    public g2e(byte b2) {
        this.a = b2;
    }

    public final boolean a(int i2) {
        kve kveVar;
        switch (this.a) {
            case 0:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return true;
                    default:
                        return false;
                }
            case 1:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        break;
                    default:
                        switch (i2) {
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                                break;
                            default:
                                return false;
                        }
                }
                return true;
            case 2:
                if (zzb.d(i2) == 0) {
                    return false;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                kveVar = null;
                            } else {
                                kveVar = kve.ALTERNATIVE_BILLING_ACTION;
                            }
                        } else {
                            kveVar = kve.LOCAL_PURCHASES_UPDATED_ACTION;
                        }
                    } else {
                        kveVar = kve.PURCHASES_UPDATED_ACTION;
                    }
                } else {
                    kveVar = kve.BROADCAST_ACTION_UNSPECIFIED;
                }
                if (kveVar == null) {
                    return false;
                }
                return true;
            case 4:
                if (i2 != 0 && i2 != 1 && i2 != 2 && i2 != 3) {
                    return false;
                }
                return true;
            case 5:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                        return true;
                    case 14:
                    case 15:
                    case 16:
                    default:
                        return false;
                }
            case 6:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return true;
                    default:
                        return false;
                }
            default:
                if (i2 != 0 && i2 != 1) {
                    return false;
                }
                return true;
        }
    }
}
