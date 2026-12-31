package defpackage;
public abstract class bei {
    public static final Object a(ky9 ky9Var, ky9 ky9Var2, vu4 vu4Var) {
        Object fq2Var;
        Object C;
        try {
            pef.a(2, vu4Var);
            fq2Var = vu4Var.invoke(ky9Var2, ky9Var);
        } catch (Throwable th) {
            fq2Var = new fq2(th, false);
        }
        dy2 dy2Var = dy2.a;
        if (fq2Var != dy2Var && (C = ky9Var.C(fq2Var)) != hog.b) {
            if (!(C instanceof fq2)) {
                return hog.a(C);
            }
            throw ((fq2) C).a;
        }
        return dy2Var;
    }
}
