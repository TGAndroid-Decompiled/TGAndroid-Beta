package defpackage;
public abstract class smd {
    public static final sy5 a = new sy5("NO_THREAD_ELEMENTS", (byte) 1);
    public static final hn2 b = new hn2((byte) 6);
    public static final hn2 c = new hn2((byte) 7);
    public static final hn2 d = new hn2((byte) 8);

    public static final void a(xx2 xx2Var, Object obj) {
        if (obj != a) {
            if (obj instanceof cvb) {
                tx2[] tx2VarArr = ((cvb) obj).b;
                int length = tx2VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                tx2 tx2Var = tx2VarArr[length];
                throw null;
            }
            xx2Var.fold(null, c).getClass();
            fhc.d();
        }
    }

    public static final Object b(xx2 xx2Var) {
        Object fold = xx2Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(xx2 xx2Var, Object obj) {
        if (obj == null) {
            obj = b(xx2Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return xx2Var.fold(new cvb(((Number) obj).intValue(), xx2Var), d);
        }
        fhc.d();
        return null;
    }
}
