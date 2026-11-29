package defpackage;

import org.telegram.ui.ActionBar.e;
public final class kr1 extends cm0 {
    public final byte s;
    public final zv1 w;

    public kr1(zv1 zv1Var, wqb wqbVar, int i, byte b) {
        super(i, wqbVar);
        this.s = b;
        this.w = zv1Var;
    }

    @Override
    public final int Q1() {
        int i;
        int i2;
        byte b = this.s;
        zv1 zv1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) zv1Var).currentAccount;
                if (!swd.d(i, zv1Var.Ca)) {
                    return co2.p(zv1Var.getThemedColor(brb.Je), 255);
                }
                xv1 xv1Var = zv1Var.Ca;
                if (xv1Var != null && !xv1Var.a()) {
                    a();
                    return co2.p(this.d, 216);
                }
                a();
                return this.d;
            case 1:
                return zv1Var.x.Q1();
            default:
                i2 = ((e) zv1Var).currentAccount;
                if (!swd.d(i2, zv1Var.Ca)) {
                    return co2.p(zv1Var.getThemedColor(brb.d6), 255);
                }
                xv1 xv1Var2 = zv1Var.Ca;
                if (xv1Var2 != null && !xv1Var2.a()) {
                    a();
                    return co2.p(this.d, 216);
                }
                a();
                return this.d;
        }
    }

    @Override
    public final int X() {
        xv1 xv1Var;
        switch (this.s) {
            case 0:
                int X = super.X();
                if (X != 0 && (xv1Var = this.w.Ca) != null && xv1Var.a()) {
                    return 385875967;
                }
                return X;
            case 1:
                return 0;
            default:
                return super.X();
        }
    }

    @Override
    public final int x0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.x0();
        }
    }
}
