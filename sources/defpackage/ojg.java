package defpackage;
public abstract class ojg {
    public static final mv2 a = new mv2("NO_THREAD_ELEMENTS", (byte) 3);
    public static final uo2 b = new uo2((byte) 6);
    public static final uo2 c = new uo2((byte) 7);
    public static final uo2 d = new uo2((byte) 8);

    public static final void a(jz2 jz2Var, Object obj) {
        if (obj != a) {
            if (obj instanceof epe) {
                fz2[] fz2VarArr = ((epe) obj).b;
                int length = fz2VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                fz2 fz2Var = fz2VarArr[length];
                throw null;
            }
            jz2Var.fold(null, c).getClass();
            cze.e();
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
            return jz2Var.fold(new epe(((Number) obj).intValue(), jz2Var), d);
        }
        cze.e();
        return null;
    }
}
