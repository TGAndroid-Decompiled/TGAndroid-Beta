package defpackage;
public abstract class vhd {
    public static final px5 a = new px5("COMPLETING_ALREADY", (byte) 1);
    public static final px5 b = new px5("COMPLETING_WAITING_CHILDREN", (byte) 1);
    public static final px5 c = new px5("COMPLETING_RETRY", (byte) 1);
    public static final px5 d = new px5("TOO_LATE_TO_CANCEL", (byte) 1);
    public static final px5 e = new px5("SEALED", (byte) 1);
    public static final z24 f = new z24(false);
    public static final z24 g = new z24(true);

    public static final Object a(Object obj) {
        hq5 hq5Var;
        if (obj instanceof hq5) {
            hq5Var = (hq5) obj;
        } else {
            hq5Var = null;
        }
        if (hq5Var != null) {
            return hq5Var.a;
        }
        return obj;
    }
}
