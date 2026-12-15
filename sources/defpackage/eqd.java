package defpackage;
public abstract class eqd {
    public static final yk9 a = new yk9("COMPLETING_ALREADY", (byte) 1);
    public static final yk9 b = new yk9("COMPLETING_WAITING_CHILDREN", (byte) 1);
    public static final yk9 c = new yk9("COMPLETING_RETRY", (byte) 1);
    public static final yk9 d = new yk9("TOO_LATE_TO_CANCEL", (byte) 1);
    public static final yk9 e = new yk9("SEALED", (byte) 1);
    public static final q54 f = new q54(false);
    public static final q54 g = new q54(true);

    public static final Object a(Object obj) {
        rv5 rv5Var;
        if (obj instanceof rv5) {
            rv5Var = (rv5) obj;
        } else {
            rv5Var = null;
        }
        if (rv5Var != null) {
            return rv5Var.a;
        }
        return obj;
    }
}
