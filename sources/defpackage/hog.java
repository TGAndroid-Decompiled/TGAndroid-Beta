package defpackage;
public abstract class hog {
    public static final xt2 a = new xt2("COMPLETING_ALREADY", (byte) 4);
    public static final xt2 b = new xt2("COMPLETING_WAITING_CHILDREN", (byte) 4);
    public static final xt2 c = new xt2("COMPLETING_RETRY", (byte) 4);
    public static final xt2 d = new xt2("TOO_LATE_TO_CANCEL", (byte) 4);
    public static final xt2 e = new xt2("SEALED", (byte) 4);
    public static final y34 f = new y34(false);
    public static final y34 g = new y34(true);

    public static final Object a(Object obj) {
        qs5 qs5Var;
        if (obj instanceof qs5) {
            qs5Var = (qs5) obj;
        } else {
            qs5Var = null;
        }
        if (qs5Var != null) {
            return qs5Var.a;
        }
        return obj;
    }
}
