package defpackage;
public abstract class qwd {
    public static final kf3 a = new kf3("NO_THREAD_ELEMENTS", (byte) 2);
    public static final hp2 b = new hp2((byte) 6);
    public static final hp2 c = new hp2((byte) 7);
    public static final hp2 d = new hp2((byte) 8);

    public static final void a(a03 a03Var, Object obj) {
        if (obj != a) {
            if (obj instanceof a4c) {
                wz2[] wz2VarArr = ((a4c) obj).b;
                int length = wz2VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                wz2 wz2Var = wz2VarArr[length];
                throw null;
            }
            a03Var.fold(null, c).getClass();
            xhc.e();
        }
    }

    public static final Object b(a03 a03Var) {
        Object fold = a03Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(a03 a03Var, Object obj) {
        if (obj == null) {
            obj = b(a03Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return a03Var.fold(new a4c(((Number) obj).intValue(), a03Var), d);
        }
        xhc.e();
        return null;
    }
}
