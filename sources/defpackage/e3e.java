package defpackage;
public abstract class e3e {
    public static final e36 a = new e36("COMPLETING_ALREADY", (byte) 2);
    public static final e36 b = new e36("COMPLETING_WAITING_CHILDREN", (byte) 2);
    public static final e36 c = new e36("COMPLETING_RETRY", (byte) 2);
    public static final e36 d = new e36("TOO_LATE_TO_CANCEL", (byte) 2);
    public static final e36 e = new e36("SEALED", (byte) 2);
    public static final r94 f = new r94(false);
    public static final r94 g = new r94(true);

    public static final Object a(Object obj) {
        w16 w16Var;
        if (obj instanceof w16) {
            w16Var = (w16) obj;
        } else {
            w16Var = null;
        }
        if (w16Var != null) {
            return w16Var.a;
        }
        return obj;
    }
}
