package defpackage;

import org.telegram.ui.ActionBar.e;
public final class rr1 extends em0 {
    public final byte s;
    public final gw1 w;

    public rr1(gw1 gw1Var, nvb nvbVar, int i, byte b) {
        super(i, nvbVar);
        this.s = b;
        this.w = gw1Var;
    }

    @Override
    public final int D0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.D0();
        }
    }

    @Override
    public final int U() {
        ew1 ew1Var;
        switch (this.s) {
            case 0:
                int U = super.U();
                if (U != 0 && (ew1Var = this.w.Da) != null && ew1Var.b()) {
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
    public final int a2() {
        int i;
        int i2;
        byte b = this.s;
        gw1 gw1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) gw1Var).currentAccount;
                if (!c2e.d(i, gw1Var.Da)) {
                    return qo2.o(gw1Var.getThemedColor(svb.Je), 255);
                }
                ew1 ew1Var = gw1Var.Da;
                if (ew1Var != null && !ew1Var.b()) {
                    a();
                    return qo2.o(this.d, 216);
                }
                a();
                return this.d;
            case 1:
                return gw1Var.x.a2();
            default:
                i2 = ((e) gw1Var).currentAccount;
                if (!c2e.d(i2, gw1Var.Da)) {
                    return qo2.o(gw1Var.getThemedColor(svb.d6), 255);
                }
                ew1 ew1Var2 = gw1Var.Da;
                if (ew1Var2 != null && !ew1Var2.b()) {
                    a();
                    return qo2.o(this.d, 216);
                }
                a();
                return this.d;
        }
    }
}
