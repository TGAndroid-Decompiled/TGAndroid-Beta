package defpackage;
public abstract class sjd {
    public static final sy5 a = new sy5("COMPLETING_ALREADY", (byte) 1);
    public static final sy5 b = new sy5("COMPLETING_WAITING_CHILDREN", (byte) 1);
    public static final sy5 c = new sy5("COMPLETING_RETRY", (byte) 1);
    public static final sy5 d = new sy5("TOO_LATE_TO_CANCEL", (byte) 1);
    public static final sy5 e = new sy5("SEALED", (byte) 1);
    public static final c34 f = new c34(false);
    public static final c34 g = new c34(true);

    public static final Object a(Object obj) {
        lr5 lr5Var;
        if (obj instanceof lr5) {
            lr5Var = (lr5) obj;
        } else {
            lr5Var = null;
        }
        if (lr5Var != null) {
            return lr5Var.a;
        }
        return obj;
    }
}
