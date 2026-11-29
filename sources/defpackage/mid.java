package defpackage;
public abstract class mid {
    public static final ky5 a = new ky5("COMPLETING_ALREADY", (byte) 1);
    public static final ky5 b = new ky5("COMPLETING_WAITING_CHILDREN", (byte) 1);
    public static final ky5 c = new ky5("COMPLETING_RETRY", (byte) 1);
    public static final ky5 d = new ky5("TOO_LATE_TO_CANCEL", (byte) 1);
    public static final ky5 e = new ky5("SEALED", (byte) 1);
    public static final v34 f = new v34(false);
    public static final v34 g = new v34(true);

    public static final Object a(Object obj) {
        dr5 dr5Var;
        if (obj instanceof dr5) {
            dr5Var = (dr5) obj;
        } else {
            dr5Var = null;
        }
        if (dr5Var != null) {
            return dr5Var.a;
        }
        return obj;
    }
}
