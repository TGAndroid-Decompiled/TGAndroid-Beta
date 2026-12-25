package defpackage;

import org.telegram.ui.ActionBar.e;
public final class it1 extends ao0 {
    public final byte s;
    public final wx1 w;

    public it1(wx1 wx1Var, z6c z6cVar, int i, byte b) {
        super(i, z6cVar);
        this.s = b;
        this.w = wx1Var;
    }

    @Override
    public final int A1() {
        switch (this.s) {
            case 2:
                return e().A1();
            default:
                return super.A1();
        }
    }

    @Override
    public final int E0() {
        switch (this.s) {
            case 1:
                return 0;
            case 2:
                return e().E0();
            default:
                return super.E0();
        }
    }

    public final ao0 e() {
        ux1 ux1Var;
        boolean z = xwa.B0;
        wx1 wx1Var = this.w;
        if (z && (ux1Var = wx1Var.Ma) != null && ux1Var.a()) {
            return wx1Var.x;
        }
        return wx1Var.y;
    }

    @Override
    public final int i() {
        int i;
        int i2;
        byte b = this.s;
        wx1 wx1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) wx1Var).currentAccount;
                if (!che.d(i, wx1Var.Ma)) {
                    return d7c.E(mr2.p(wx1Var.getThemedColor(d7c.De), 255), wx1Var.Ma);
                }
                ux1 ux1Var = wx1Var.Ma;
                if (ux1Var != null && !ux1Var.a()) {
                    a();
                    return mr2.p(this.d, 216);
                }
                a();
                return d7c.E(this.d, wx1Var.Ma);
            case 1:
                return wx1Var.x.i();
            case 2:
                return e().i();
            default:
                i2 = ((e) wx1Var).currentAccount;
                if (!che.d(i2, wx1Var.Ma)) {
                    return mr2.p(wx1Var.getThemedColor(d7c.X5), 255);
                }
                ux1 ux1Var2 = wx1Var.Ma;
                if (ux1Var2 != null && !ux1Var2.a()) {
                    a();
                    return mr2.p(this.d, 216);
                }
                a();
                return this.d;
        }
    }

    @Override
    public final int j0() {
        ux1 ux1Var;
        switch (this.s) {
            case 0:
                int j0 = super.j0();
                if (j0 != 0 && (ux1Var = this.w.Ma) != null && ux1Var.a()) {
                    return 385875967;
                }
                return j0;
            case 1:
                return 0;
            case 2:
                return e().j0();
            default:
                return super.j0();
        }
    }

    @Override
    public final int l1() {
        switch (this.s) {
            case 2:
                return e().l1();
            default:
                return super.l1();
        }
    }

    @Override
    public final int x0() {
        switch (this.s) {
            case 2:
                return e().x0();
            default:
                return super.x0();
        }
    }
}
