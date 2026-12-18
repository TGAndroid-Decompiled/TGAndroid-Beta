package defpackage;
public abstract class q0e {
    public static final cv3 a = new cv3("COMPLETING_ALREADY", (byte) 3);
    public static final cv3 b = new cv3("COMPLETING_WAITING_CHILDREN", (byte) 3);
    public static final cv3 c = new cv3("COMPLETING_RETRY", (byte) 3);
    public static final cv3 d = new cv3("TOO_LATE_TO_CANCEL", (byte) 3);
    public static final cv3 e = new cv3("SEALED", (byte) 3);
    public static final k84 f = new k84(false);
    public static final k84 g = new k84(true);

    public static final Object a(Object obj) {
        p06 p06Var;
        if (obj instanceof p06) {
            p06Var = (p06) obj;
        } else {
            p06Var = null;
        }
        if (p06Var != null) {
            return p06Var.a;
        }
        return obj;
    }
}
