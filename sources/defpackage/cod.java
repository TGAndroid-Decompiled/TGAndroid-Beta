package defpackage;
public abstract class cod {
    public static final qv2 a = new qv2("COMPLETING_ALREADY", (byte) 3);
    public static final qv2 b = new qv2("COMPLETING_WAITING_CHILDREN", (byte) 3);
    public static final qv2 c = new qv2("COMPLETING_RETRY", (byte) 3);
    public static final qv2 d = new qv2("TOO_LATE_TO_CANCEL", (byte) 3);
    public static final qv2 e = new qv2("SEALED", (byte) 3);
    public static final a54 f = new a54(false);
    public static final a54 g = new a54(true);

    public static final Object a(Object obj) {
        uu5 uu5Var;
        if (obj instanceof uu5) {
            uu5Var = (uu5) obj;
        } else {
            uu5Var = null;
        }
        if (uu5Var != null) {
            return uu5Var.a;
        }
        return obj;
    }
}
