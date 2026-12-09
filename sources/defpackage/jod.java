package defpackage;
public abstract class jod {
    public static final sv2 a = new sv2("COMPLETING_ALREADY", (byte) 3);
    public static final sv2 b = new sv2("COMPLETING_WAITING_CHILDREN", (byte) 3);
    public static final sv2 c = new sv2("COMPLETING_RETRY", (byte) 3);
    public static final sv2 d = new sv2("TOO_LATE_TO_CANCEL", (byte) 3);
    public static final sv2 e = new sv2("SEALED", (byte) 3);
    public static final c54 f = new c54(false);
    public static final c54 g = new c54(true);

    public static final Object a(Object obj) {
        vu5 vu5Var;
        if (obj instanceof vu5) {
            vu5Var = (vu5) obj;
        } else {
            vu5Var = null;
        }
        if (vu5Var != null) {
            return vu5Var.a;
        }
        return obj;
    }
}
