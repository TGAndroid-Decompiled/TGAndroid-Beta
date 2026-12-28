package defpackage;

import org.telegram.ui.ActionBar.e;
public final class sr1 extends bn0 {
    public final byte s;
    public final yv1 w;

    public sr1(yv1 yv1Var, wie wieVar, int i, byte b) {
        super(i, wieVar);
        this.s = b;
        this.w = yv1Var;
    }

    @Override
    public final int D0() {
        switch (this.s) {
            case 2:
                return e().D0();
            default:
                return super.D0();
        }
    }

    @Override
    public final int M1() {
        switch (this.s) {
            case 2:
                return e().M1();
            default:
                return super.M1();
        }
    }

    @Override
    public final int O0() {
        switch (this.s) {
            case 1:
                return 0;
            case 2:
                return e().O0();
            default:
                return super.O0();
        }
    }

    public final bn0 e() {
        wv1 wv1Var;
        boolean z = fna.B0;
        yv1 yv1Var = this.w;
        if (z && (wv1Var = yv1Var.Na) != null && wv1Var.a()) {
            return yv1Var.x;
        }
        return yv1Var.y;
    }

    @Override
    public final int l() {
        int i;
        int i2;
        byte b = this.s;
        yv1 yv1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) yv1Var).currentAccount;
                if (!ksg.d(i, yv1Var.Na)) {
                    return aje.E(ro2.p(yv1Var.getThemedColor(aje.De), 255), yv1Var.Na);
                }
                wv1 wv1Var = yv1Var.Na;
                if (wv1Var != null && !wv1Var.a()) {
                    a();
                    return ro2.p(this.d, 216);
                }
                a();
                return aje.E(this.d, yv1Var.Na);
            case 1:
                return yv1Var.x.l();
            case 2:
                return e().l();
            default:
                i2 = ((e) yv1Var).currentAccount;
                if (!ksg.d(i2, yv1Var.Na)) {
                    return ro2.p(yv1Var.getThemedColor(aje.X5), 255);
                }
                wv1 wv1Var2 = yv1Var.Na;
                if (wv1Var2 != null && !wv1Var2.a()) {
                    a();
                    return ro2.p(this.d, 216);
                }
                a();
                return this.d;
        }
    }

    @Override
    public final int l0() {
        wv1 wv1Var;
        switch (this.s) {
            case 0:
                int l0 = super.l0();
                if (l0 != 0 && (wv1Var = this.w.Na) != null && wv1Var.a()) {
                    return 385875967;
                }
                return l0;
            case 1:
                return 0;
            case 2:
                return e().l0();
            default:
                return super.l0();
        }
    }

    @Override
    public final int v1() {
        switch (this.s) {
            case 2:
                return e().v1();
            default:
                return super.v1();
        }
    }
}
