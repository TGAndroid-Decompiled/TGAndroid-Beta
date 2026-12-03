package defpackage;

import org.telegram.ui.ActionBar.e;
public final class mr1 extends am0 {
    public final byte s;
    public final cw1 w;

    public mr1(cw1 cw1Var, stb stbVar, int i, byte b) {
        super(i, stbVar);
        this.s = b;
        this.w = cw1Var;
    }

    @Override
    public final int Q1() {
        int i;
        int i2;
        byte b = this.s;
        cw1 cw1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) cw1Var).currentAccount;
                if (!h0e.d(i, cw1Var.Da)) {
                    return mo2.o(cw1Var.getThemedColor(wtb.Je), 255);
                }
                aw1 aw1Var = cw1Var.Da;
                if (aw1Var != null && !aw1Var.b()) {
                    a();
                    return mo2.o(this.d, 216);
                }
                a();
                return this.d;
            case 1:
                return cw1Var.x.Q1();
            default:
                i2 = ((e) cw1Var).currentAccount;
                if (!h0e.d(i2, cw1Var.Da)) {
                    return mo2.o(cw1Var.getThemedColor(wtb.d6), 255);
                }
                aw1 aw1Var2 = cw1Var.Da;
                if (aw1Var2 != null && !aw1Var2.b()) {
                    a();
                    return mo2.o(this.d, 216);
                }
                a();
                return this.d;
        }
    }

    @Override
    public final int V() {
        aw1 aw1Var;
        switch (this.s) {
            case 0:
                int V = super.V();
                if (V != 0 && (aw1Var = this.w.Da) != null && aw1Var.b()) {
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
