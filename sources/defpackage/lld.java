package defpackage;
public abstract class lld {
    public static final ky5 a = new ky5("NO_THREAD_ELEMENTS", (byte) 1);
    public static final eo2 b = new eo2((byte) 6);
    public static final eo2 c = new eo2((byte) 7);
    public static final eo2 d = new eo2((byte) 8);

    public static final void a(sy2 sy2Var, Object obj) {
        if (obj != a) {
            if (obj instanceof hub) {
                oy2[] oy2VarArr = ((hub) obj).b;
                int length = oy2VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                oy2 oy2Var = oy2VarArr[length];
                throw null;
            }
            sy2Var.fold(null, c).getClass();
            xjc.d();
        }
    }

    public static final Object b(sy2 sy2Var) {
        Object fold = sy2Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(sy2 sy2Var, Object obj) {
        if (obj == null) {
            obj = b(sy2Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return sy2Var.fold(new hub(((Number) obj).intValue(), sy2Var), d);
        }
        xjc.d();
        return null;
    }
}
