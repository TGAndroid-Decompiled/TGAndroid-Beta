package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ur1 extends km0 {
    public final byte s;
    public final hw1 w;

    public ur1(hw1 hw1Var, ewb ewbVar, int i, byte b) {
        super(i, ewbVar);
        this.s = b;
        this.w = hw1Var;
    }

    @Override
    public final int F0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.F0();
        }
    }

    @Override
    public final int U() {
        fw1 fw1Var;
        switch (this.s) {
            case 0:
                int U = super.U();
                if (U != 0 && (fw1Var = this.w.Ha) != null && fw1Var.b()) {
                    return 385875967;
                }
                return U;
            case 1:
                return 0;
            default:
                return super.U();
        }
    }

    @Override
    public final int b2() {
        int i;
        int i2;
        byte b = this.s;
        hw1 hw1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) hw1Var).currentAccount;
                if (!o2e.d(i, hw1Var.Ha)) {
                    return vo2.o(hw1Var.getThemedColor(jwb.Je), 255);
                }
                fw1 fw1Var = hw1Var.Ha;
                if (fw1Var != null && !fw1Var.b()) {
                    a();
                    return vo2.o(this.d, 216);
                }
                a();
                return this.d;
            case 1:
                return hw1Var.x.b2();
            default:
                i2 = ((e) hw1Var).currentAccount;
                if (!o2e.d(i2, hw1Var.Ha)) {
                    return vo2.o(hw1Var.getThemedColor(jwb.d6), 255);
                }
                fw1 fw1Var2 = hw1Var.Ha;
                if (fw1Var2 != null && !fw1Var2.b()) {
                    a();
                    return vo2.o(this.d, 216);
                }
                a();
                return this.d;
        }
    }
}
