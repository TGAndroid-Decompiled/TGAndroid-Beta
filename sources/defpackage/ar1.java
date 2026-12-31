package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ar1 extends vm0 {
    public final byte s;
    public final wu1 w;

    public ar1(wu1 wu1Var, wue wueVar, int i, byte b) {
        super(i, wueVar);
        this.s = b;
        this.w = wu1Var;
    }

    @Override
    public final int C0() {
        switch (this.s) {
            case 1:
                return 0;
            case 2:
                return e().C0();
            default:
                return super.C0();
        }
    }

    @Override
    public final int a0() {
        uu1 uu1Var;
        switch (this.s) {
            case 0:
                int a0 = super.a0();
                if (a0 != 0 && (uu1Var = this.w.Na) != null && uu1Var.a()) {
                    return 385875967;
                }
                return a0;
            case 1:
                return 0;
            case 2:
                return e().a0();
            default:
                return super.a0();
        }
    }

    public final vm0 e() {
        uu1 uu1Var;
        boolean z = oia.B0;
        wu1 wu1Var = this.w;
        if (z && (uu1Var = wu1Var.Na) != null && uu1Var.a()) {
            return wu1Var.x;
        }
        return wu1Var.y;
    }

    @Override
    public final int f1() {
        switch (this.s) {
            case 2:
                return e().f1();
            default:
                return super.f1();
        }
    }

    @Override
    public final int j() {
        int i;
        int i2;
        byte b = this.s;
        wu1 wu1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) wu1Var).currentAccount;
                if (!u3h.d(i, wu1Var.Na)) {
                    return ave.E(en2.p(wu1Var.getThemedColor(ave.De), 255), wu1Var.Na);
                }
                uu1 uu1Var = wu1Var.Na;
                if (uu1Var != null && !uu1Var.a()) {
                    a();
                    return en2.p(this.d, 216);
                }
                a();
                return ave.E(this.d, wu1Var.Na);
            case 1:
                return wu1Var.x.j();
            case 2:
                return e().j();
            default:
                i2 = ((e) wu1Var).currentAccount;
                if (!u3h.d(i2, wu1Var.Na)) {
                    return en2.p(wu1Var.getThemedColor(ave.X5), 255);
                }
                uu1 uu1Var2 = wu1Var.Na;
                if (uu1Var2 != null && !uu1Var2.a()) {
                    a();
                    return en2.p(this.d, 216);
                }
                a();
                return this.d;
        }
    }

    @Override
    public final int o1() {
        switch (this.s) {
            case 2:
                return e().o1();
            default:
                return super.o1();
        }
    }

    @Override
    public final int y0() {
        switch (this.s) {
            case 2:
                return e().y0();
            default:
                return super.y0();
        }
    }
}
