package defpackage;
public abstract class lnd {
    public static final ct8 a = new ct8("COMPLETING_ALREADY", (byte) 19);
    public static final ct8 b = new ct8("COMPLETING_WAITING_CHILDREN", (byte) 19);
    public static final ct8 c = new ct8("COMPLETING_RETRY", (byte) 19);
    public static final ct8 d = new ct8("TOO_LATE_TO_CANCEL", (byte) 19);
    public static final ct8 e = new ct8("SEALED", (byte) 19);
    public static final u44 f = new u44(false);
    public static final u44 g = new u44(true);

    public static final Object a(Object obj) {
        kt5 kt5Var;
        if (obj instanceof kt5) {
            kt5Var = (kt5) obj;
        } else {
            kt5Var = null;
        }
        if (kt5Var != null) {
            return kt5Var.a;
        }
        return obj;
    }
}
