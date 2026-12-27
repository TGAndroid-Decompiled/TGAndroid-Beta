package defpackage;

import org.telegram.ui.ActionBar.e;
public final class et1 extends xn0 {
    public final byte s;
    public final rx1 w;

    public et1(rx1 rx1Var, krd krdVar, int i, byte b) {
        super(i, krdVar);
        this.s = b;
        this.w = rx1Var;
    }

    @Override
    public final int E1() {
        switch (this.s) {
            case 2:
                return e().E1();
            default:
                return super.E1();
        }
    }

    @Override
    public final int G0() {
        switch (this.s) {
            case 1:
                return 0;
            case 2:
                return e().G0();
            default:
                return super.G0();
        }
    }

    public final xn0 e() {
        px1 px1Var;
        boolean z = pxa.B0;
        rx1 rx1Var = this.w;
        if (z && (px1Var = rx1Var.Na) != null && px1Var.a()) {
            return rx1Var.x;
        }
        return rx1Var.y;
    }

    @Override
    public final int l() {
        int i;
        int i2;
        byte b = this.s;
        rx1 rx1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) rx1Var).currentAccount;
                if (!r1g.d(i, rx1Var.Na)) {
                    return ord.E(gr2.p(rx1Var.getThemedColor(ord.De), 255), rx1Var.Na);
                }
                px1 px1Var = rx1Var.Na;
                if (px1Var != null && !px1Var.a()) {
                    a();
                    return gr2.p(this.d, 216);
                }
                a();
                return ord.E(this.d, rx1Var.Na);
            case 1:
                return rx1Var.x.l();
            case 2:
                return e().l();
            default:
                i2 = ((e) rx1Var).currentAccount;
                if (!r1g.d(i2, rx1Var.Na)) {
                    return gr2.p(rx1Var.getThemedColor(ord.X5), 255);
                }
                px1 px1Var2 = rx1Var.Na;
                if (px1Var2 != null && !px1Var2.a()) {
                    a();
                    return gr2.p(this.d, 216);
                }
                a();
                return this.d;
        }
    }

    @Override
    public final int m0() {
        px1 px1Var;
        switch (this.s) {
            case 0:
                int m0 = super.m0();
                if (m0 != 0 && (px1Var = this.w.Na) != null && px1Var.a()) {
                    return 385875967;
                }
                return m0;
            case 1:
                return 0;
            case 2:
                return e().m0();
            default:
                return super.m0();
        }
    }

    @Override
    public final int p1() {
        switch (this.s) {
            case 2:
                return e().p1();
            default:
                return super.p1();
        }
    }

    @Override
    public final int z0() {
        switch (this.s) {
            case 2:
                return e().z0();
            default:
                return super.z0();
        }
    }
}
