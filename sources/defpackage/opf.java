package defpackage;
public abstract class opf {
    public static final dy2 a = new dy2("NO_THREAD_ELEMENTS", (byte) 3);
    public static final ir2 b = new ir2((byte) 6);
    public static final ir2 c = new ir2((byte) 7);
    public static final ir2 d = new ir2((byte) 8);

    public static final void a(c23 c23Var, Object obj) {
        if (obj != a) {
            if (obj instanceof bvd) {
                y13[] y13VarArr = ((bvd) obj).b;
                int length = y13VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                y13 y13Var = y13VarArr[length];
                throw null;
            }
            c23Var.fold(null, c).getClass();
            zwd.f();
        }
    }

    public static final Object b(c23 c23Var) {
        Object fold = c23Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(c23 c23Var, Object obj) {
        if (obj == null) {
            obj = b(c23Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return c23Var.fold(new bvd(((Number) obj).intValue(), c23Var), d);
        }
        zwd.f();
        return null;
    }
}
