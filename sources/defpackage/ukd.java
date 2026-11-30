package defpackage;
public abstract class ukd {
    public static final px5 a = new px5("NO_THREAD_ELEMENTS", (byte) 1);
    public static final gn2 b = new gn2((byte) 6);
    public static final gn2 c = new gn2((byte) 7);
    public static final gn2 d = new gn2((byte) 8);

    public static final void a(vx2 vx2Var, Object obj) {
        if (obj != a) {
            if (obj instanceof utb) {
                rx2[] rx2VarArr = ((utb) obj).b;
                int length = rx2VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                rx2 rx2Var = rx2VarArr[length];
                throw null;
            }
            vx2Var.fold(null, c).getClass();
            wtb.o();
        }
    }

    public static final Object b(vx2 vx2Var) {
        Object fold = vx2Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(vx2 vx2Var, Object obj) {
        if (obj == null) {
            obj = b(vx2Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return vx2Var.fold(new utb(((Number) obj).intValue(), vx2Var), d);
        }
        wtb.o();
        return null;
    }
}
