package defpackage;

import org.telegram.ui.ActionBar.e;
public final class sr1 extends km0 {
    public final byte s;
    public final gw1 w;

    public sr1(gw1 gw1Var, yxb yxbVar, int i, byte b) {
        super(i, yxbVar);
        this.s = b;
        this.w = gw1Var;
    }

    @Override
    public final int A0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.A0();
        }
    }

    @Override
    public final int K1() {
        int i;
        int i2;
        byte b = this.s;
        gw1 gw1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) gw1Var).currentAccount;
                if (!q4e.d(i, gw1Var.Ga)) {
                    return hp2.o(gw1Var.getThemedColor(cyb.De), 255);
                }
                ew1 ew1Var = gw1Var.Ga;
                if (ew1Var != null && !ew1Var.a()) {
                    a();
                    return hp2.o(this.d, 216);
                }
                a();
                return this.d;
            case 1:
                return gw1Var.x.K1();
            default:
                i2 = ((e) gw1Var).currentAccount;
                if (!q4e.d(i2, gw1Var.Ga)) {
                    return hp2.o(gw1Var.getThemedColor(cyb.X5), 255);
                }
                ew1 ew1Var2 = gw1Var.Ga;
                if (ew1Var2 != null && !ew1Var2.a()) {
                    a();
                    return hp2.o(this.d, 216);
                }
                a();
                return this.d;
        }
    }

    @Override
    public final int M() {
        ew1 ew1Var;
        switch (this.s) {
            case 0:
                int M = super.M();
                if (M != 0 && (ew1Var = this.w.Ga) != null && ew1Var.a()) {
                    return 385875967;
                }
                return M;
            case 1:
                return 0;
            default:
                return super.M();
        }
    }
}
