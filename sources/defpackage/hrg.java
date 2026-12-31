package defpackage;
public abstract class hrg {
    public static final xt2 a = new xt2("NO_THREAD_ELEMENTS", (byte) 4);
    public static final gn2 b = new gn2((byte) 6);
    public static final gn2 c = new gn2((byte) 7);
    public static final gn2 d = new gn2((byte) 8);

    public static final void a(ux2 ux2Var, Object obj) {
        if (obj != a) {
            if (obj instanceof aye) {
                qx2[] qx2VarArr = ((aye) obj).b;
                int length = qx2VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                qx2 qx2Var = qx2VarArr[length];
                throw null;
            }
            ux2Var.fold(null, c).getClass();
            v8f.e();
        }
    }

    public static final Object b(ux2 ux2Var) {
        Object fold = ux2Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(ux2 ux2Var, Object obj) {
        if (obj == null) {
            obj = b(ux2Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return ux2Var.fold(new aye(((Number) obj).intValue(), ux2Var), d);
        }
        v8f.e();
        return null;
    }
}
