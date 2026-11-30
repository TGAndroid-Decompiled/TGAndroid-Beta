package defpackage;
public final class gg2 implements tl6, tqa {
    public final byte a;
    public final hg2 b;

    public gg2(hg2 hg2Var, byte b) {
        this.a = b;
        this.b = hg2Var;
    }

    @Override
    public final boolean a(ul6 ul6Var, boolean z) {
        lg2 lg2Var = this.b.d;
        return lg2Var.h0(lg2Var.a.E(((Integer) ul6Var.getTag()).intValue()), !z, ul6Var);
    }

    @Override
    public final void l(int i) {
        byte b = this.a;
        boolean z = true;
        hg2 hg2Var = this.b;
        switch (b) {
            case 1:
                lg2 lg2Var = hg2Var.d;
                if (lg2Var.r != null) {
                    int i2 = lg2Var.p1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    lg2Var.p1 = i;
                    if (z) {
                        fg2 z0 = lg2Var.z0();
                        lg2Var.E0();
                        lg2Var.C0(z0);
                    }
                    lg2Var.a.g(lg2Var.P0);
                    return;
                }
                return;
            default:
                hg2Var.d.s1 = i + 1;
                return;
        }
    }

    @Override
    public final void o() {
        byte b = this.a;
    }

    private final void b() {
    }

    private final void c() {
    }
}
