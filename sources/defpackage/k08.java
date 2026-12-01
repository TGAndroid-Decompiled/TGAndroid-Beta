package defpackage;
public final class k08 implements xt3 {
    public final byte a;
    public final m18 b;
    public final boolean c;

    public k08(m18 m18Var, boolean z, byte b) {
        this.a = b;
        this.b = m18Var;
        this.c = z;
    }

    @Override
    public final void a(uua uuaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        m18 m18Var = this.b;
        switch (b) {
            case 0:
                w08 w08Var = m18Var.m1;
                if (uuaVar == m18Var.s1) {
                    m18Var.s1 = null;
                    if (!z2) {
                        w08Var.setVisibility(8);
                        kb8.e(m18Var.v1).g();
                        w08Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                g08 g08Var = m18Var.c1;
                if (uuaVar == m18Var.l1) {
                    m18Var.l1 = null;
                    if (!z2) {
                        g08Var.setVisibility(8);
                    }
                    g08Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
