package defpackage;

import org.telegram.ui.ActionBar.e;
public final class lr1 extends zl0 {
    public final byte s;
    public final bw1 w;

    public lr1(bw1 bw1Var, rtb rtbVar, int i, byte b) {
        super(i, rtbVar);
        this.s = b;
        this.w = bw1Var;
    }

    @Override
    public final int Q1() {
        int i;
        int i2;
        byte b = this.s;
        bw1 bw1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) bw1Var).currentAccount;
                if (!h0e.d(i, bw1Var.Da)) {
                    return lo2.o(bw1Var.getThemedColor(wtb.Je), 255);
                }
                zv1 zv1Var = bw1Var.Da;
                if (zv1Var != null && !zv1Var.b()) {
                    a();
                    return lo2.o(this.d, 216);
                }
                a();
                return this.d;
            case 1:
                return bw1Var.x.Q1();
            default:
                i2 = ((e) bw1Var).currentAccount;
                if (!h0e.d(i2, bw1Var.Da)) {
                    return lo2.o(bw1Var.getThemedColor(wtb.d6), 255);
                }
                zv1 zv1Var2 = bw1Var.Da;
                if (zv1Var2 != null && !zv1Var2.b()) {
                    a();
                    return lo2.o(this.d, 216);
                }
                a();
                return this.d;
        }
    }

    @Override
    public final int V() {
        zv1 zv1Var;
        switch (this.s) {
            case 0:
                int V = super.V();
                if (V != 0 && (zv1Var = this.w.Da) != null && zv1Var.b()) {
                    return 385875967;
                }
                return V;
            case 1:
                return 0;
            default:
                return super.V();
        }
    }

    @Override
    public final int v0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.v0();
        }
    }
}
