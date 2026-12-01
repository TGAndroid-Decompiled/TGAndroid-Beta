package defpackage;
public final class g08 implements xt3 {
    public final byte a;
    public final i18 b;
    public final boolean c;

    public g08(i18 i18Var, boolean z, byte b) {
        this.a = b;
        this.b = i18Var;
        this.c = z;
    }

    @Override
    public final void a(qua quaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        i18 i18Var = this.b;
        switch (b) {
            case 0:
                s08 s08Var = i18Var.m1;
                if (quaVar == i18Var.s1) {
                    i18Var.s1 = null;
                    if (!z2) {
                        s08Var.setVisibility(8);
                        gb8.e(i18Var.v1).g();
                        s08Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                c08 c08Var = i18Var.c1;
                if (quaVar == i18Var.l1) {
                    i18Var.l1 = null;
                    if (!z2) {
                        c08Var.setVisibility(8);
                    }
                    c08Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
