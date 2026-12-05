package defpackage;
public abstract class mqd {
    public static final ct8 a = new ct8("NO_THREAD_ELEMENTS", (byte) 19);
    public static final oo2 b = new oo2((byte) 6);
    public static final oo2 c = new oo2((byte) 7);
    public static final oo2 d = new oo2((byte) 8);

    public static final void a(jz2 jz2Var, Object obj) {
        if (obj != a) {
            if (obj instanceof syb) {
                fz2[] fz2VarArr = ((syb) obj).b;
                int length = fz2VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                fz2 fz2Var = fz2VarArr[length];
                throw null;
            }
            jz2Var.fold(null, c).getClass();
            ucc.d();
        }
    }

    public static final Object b(jz2 jz2Var) {
        Object fold = jz2Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(jz2 jz2Var, Object obj) {
        if (obj == null) {
            obj = b(jz2Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return jz2Var.fold(new syb(((Number) obj).intValue(), jz2Var), d);
        }
        ucc.d();
        return null;
    }
}
