package defpackage;
public abstract class jrd {
    public static final sv2 a = new sv2("NO_THREAD_ELEMENTS", (byte) 3);
    public static final xo2 b = new xo2((byte) 6);
    public static final xo2 c = new xo2((byte) 7);
    public static final xo2 d = new xo2((byte) 8);

    public static final void a(tz2 tz2Var, Object obj) {
        if (obj != a) {
            if (obj instanceof tzb) {
                pz2[] pz2VarArr = ((tzb) obj).b;
                int length = pz2VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                pz2 pz2Var = pz2VarArr[length];
                throw null;
            }
            tz2Var.fold(null, c).getClass();
            ffc.d();
        }
    }

    public static final Object b(tz2 tz2Var) {
        Object fold = tz2Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(tz2 tz2Var, Object obj) {
        if (obj == null) {
            obj = b(tz2Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return tz2Var.fold(new tzb(((Number) obj).intValue(), tz2Var), d);
        }
        ffc.d();
        return null;
    }
}
