package defpackage;
public abstract class itd {
    public static final bl9 a = new bl9("NO_THREAD_ELEMENTS", (byte) 1);
    public static final jp2 b = new jp2((byte) 6);
    public static final jp2 c = new jp2((byte) 7);
    public static final jp2 d = new jp2((byte) 8);

    public static final void a(d03 d03Var, Object obj) {
        if (obj != a) {
            if (obj instanceof q1c) {
                zz2[] zz2VarArr = ((q1c) obj).b;
                int length = zz2VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                zz2 zz2Var = zz2VarArr[length];
                throw null;
            }
            d03Var.fold(null, c).getClass();
            rfc.e();
        }
    }

    public static final Object b(d03 d03Var) {
        Object fold = d03Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(d03 d03Var, Object obj) {
        if (obj == null) {
            obj = b(d03Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return d03Var.fold(new q1c(((Number) obj).intValue(), d03Var), d);
        }
        rfc.e();
        return null;
    }
}
