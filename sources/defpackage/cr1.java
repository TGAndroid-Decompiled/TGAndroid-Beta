package defpackage;
public final class cr1 implements pi7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public cr1(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void a(int i) {
        i41 i41Var;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                wu1 wu1Var = ((dr1) obj).b;
                if (i > 0 && wu1Var.getParentActivity() != null) {
                    j41 b0 = j41.b0(wu1Var);
                    if (this.b) {
                        i41Var = i41.K;
                    } else {
                        i41Var = i41.M;
                    }
                    b0.m(i41Var, i, 0, 0, wu1Var.Na).j();
                    return;
                }
                return;
            default:
                t41 t41Var = (t41) obj;
                wu1 wu1Var2 = ((dr1) t41Var.c).b;
                if (i >= 50) {
                    iqb iqbVar = wu1Var2.e;
                    s8d s8dVar = wu1Var2.f;
                    boolean z = this.b;
                    sk.r(wu1Var2, true, iqbVar, s8dVar, false, false, false, z, new xc1(t41Var, z));
                    return;
                }
                wu1Var2.Sa(wu1Var2.w4, true);
                return;
        }
    }
}
