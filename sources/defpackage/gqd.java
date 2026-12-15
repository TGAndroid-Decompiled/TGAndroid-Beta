package defpackage;
public abstract class gqd {
    public static final zk9 a = new zk9("COMPLETING_ALREADY", (byte) 1);
    public static final zk9 b = new zk9("COMPLETING_WAITING_CHILDREN", (byte) 1);
    public static final zk9 c = new zk9("COMPLETING_RETRY", (byte) 1);
    public static final zk9 d = new zk9("TOO_LATE_TO_CANCEL", (byte) 1);
    public static final zk9 e = new zk9("SEALED", (byte) 1);
    public static final r54 f = new r54(false);
    public static final r54 g = new r54(true);

    public static final Object a(Object obj) {
        sv5 sv5Var;
        if (obj instanceof sv5) {
            sv5Var = (sv5) obj;
        } else {
            sv5Var = null;
        }
        if (sv5Var != null) {
            return sv5Var.a;
        }
        return obj;
    }
}
