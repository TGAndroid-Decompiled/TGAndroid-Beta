package defpackage;
public abstract class j5f {
    public static final Object a(cx9 cx9Var, cx9 cx9Var2, kt4 kt4Var) {
        Object er2Var;
        Object C;
        try {
            tac.a(2, kt4Var);
            er2Var = kt4Var.invoke(cx9Var2, cx9Var);
        } catch (Throwable th) {
            er2Var = new er2(th, false);
        }
        bz2 bz2Var = bz2.a;
        if (er2Var != bz2Var && (C = cx9Var.C(er2Var)) != mid.b) {
            if (!(C instanceof er2)) {
                return mid.a(C);
            }
            throw ((er2) C).a;
        }
        return bz2Var;
    }
}
