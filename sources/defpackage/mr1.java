package defpackage;

import org.telegram.ui.ActionBar.e;
public final class mr1 extends jm0 {
    public final byte s;
    public final zv1 w;

    public mr1(zv1 zv1Var, k0c k0cVar, int i, byte b) {
        super(i, k0cVar);
        this.s = b;
        this.w = zv1Var;
    }

    @Override
    public final int H0() {
        switch (this.s) {
            case 2:
                return e().H0();
            default:
                return super.H0();
        }
    }

    @Override
    public final int P0() {
        switch (this.s) {
            case 1:
                return 0;
            case 2:
                return e().P0();
            default:
                return super.P0();
        }
    }

    @Override
    public final int P1() {
        switch (this.s) {
            case 2:
                return e().P1();
            default:
                return super.P1();
        }
    }

    public final jm0 e() {
        xv1 xv1Var;
        zv1 zv1Var = this.w;
        if (zv1Var.R7() && (xv1Var = zv1Var.Ia) != null && xv1Var.a()) {
            return zv1Var.x;
        }
        return zv1Var.y;
    }

    @Override
    public final int j() {
        int i;
        int i2;
        byte b = this.s;
        zv1 zv1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) zv1Var).currentAccount;
                if (!v7e.d(i, zv1Var.Ia)) {
                    return p0c.E(fp2.p(zv1Var.getThemedColor(p0c.De), 255), zv1Var.Ia);
                }
                xv1 xv1Var = zv1Var.Ia;
                if (xv1Var != null && !xv1Var.a()) {
                    a();
                    return fp2.p(this.d, 216);
                }
                a();
                return p0c.E(this.d, zv1Var.Ia);
            case 1:
                return zv1Var.x.j();
            case 2:
                return e().j();
            default:
                i2 = ((e) zv1Var).currentAccount;
                if (!v7e.d(i2, zv1Var.Ia)) {
                    return fp2.p(zv1Var.getThemedColor(p0c.X5), 255);
                }
                xv1 xv1Var2 = zv1Var.Ia;
                if (xv1Var2 != null && !xv1Var2.a()) {
                    a();
                    return fp2.p(this.d, 216);
                }
                a();
                return this.d;
        }
    }

    @Override
    public final int r0() {
        xv1 xv1Var;
        switch (this.s) {
            case 0:
                int r0 = super.r0();
                if (r0 != 0 && (xv1Var = this.w.Ia) != null && xv1Var.a()) {
                    return 385875967;
                }
                return r0;
            case 1:
                return 0;
            case 2:
                return e().r0();
            default:
                return super.r0();
        }
    }

    @Override
    public final int y1() {
        switch (this.s) {
            case 2:
                return e().y1();
            default:
                return super.y1();
        }
    }
}
