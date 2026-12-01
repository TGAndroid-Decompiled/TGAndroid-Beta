package defpackage;
public abstract class vkd {
    public static final yd3 a = new yd3("COMPLETING_ALREADY", (byte) 2);
    public static final yd3 b = new yd3("COMPLETING_WAITING_CHILDREN", (byte) 2);
    public static final yd3 c = new yd3("COMPLETING_RETRY", (byte) 2);
    public static final yd3 d = new yd3("TOO_LATE_TO_CANCEL", (byte) 2);
    public static final yd3 e = new yd3("SEALED", (byte) 2);
    public static final z34 f = new z34(false);
    public static final z34 g = new z34(true);

    public static final Object a(Object obj) {
        is5 is5Var;
        if (obj instanceof is5) {
            is5Var = (is5) obj;
        } else {
            is5Var = null;
        }
        if (is5Var != null) {
            return is5Var.a;
        }
        return obj;
    }
}
