package defpackage;
public abstract class r3e {
    public static final cv3 a = new cv3("NO_THREAD_ELEMENTS", (byte) 3);
    public static final nq2 b = new nq2((byte) 6);
    public static final nq2 c = new nq2((byte) 7);
    public static final nq2 d = new nq2((byte) 8);

    public static final void a(i13 i13Var, Object obj) {
        if (obj != a) {
            if (obj instanceof v9c) {
                e13[] e13VarArr = ((v9c) obj).b;
                int length = e13VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                e13 e13Var = e13VarArr[length];
                throw null;
            }
            i13Var.fold(null, c).getClass();
            nhc.g();
        }
    }

    public static final Object b(i13 i13Var) {
        Object fold = i13Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(i13 i13Var, Object obj) {
        if (obj == null) {
            obj = b(i13Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return i13Var.fold(new v9c(((Number) obj).intValue(), i13Var), d);
        }
        nhc.g();
        return null;
    }
}
