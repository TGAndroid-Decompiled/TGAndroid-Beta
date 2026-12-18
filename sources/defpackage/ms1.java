package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ms1 extends an0 {
    public final byte s;
    public final zw1 w;

    public ms1(zw1 zw1Var, f6c f6cVar, int i, byte b) {
        super(i, f6cVar);
        this.s = b;
        this.w = zw1Var;
    }

    @Override
    public final int G0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.G0();
        }
    }

    @Override
    public final int O() {
        xw1 xw1Var;
        switch (this.s) {
            case 0:
                int O = super.O();
                if (O != 0 && (xw1Var = this.w.Ka) != null && xw1Var.a()) {
                    return 385875967;
                }
                return O;
            case 1:
                return 0;
            default:
                return super.O();
        }
    }

    @Override
    public final int j() {
        int i;
        int i2;
        byte b = this.s;
        zw1 zw1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) zw1Var).currentAccount;
                if (!pfe.d(i, zw1Var.Ka)) {
                    return lq2.o(zw1Var.getThemedColor(j6c.De), 255);
                }
                xw1 xw1Var = zw1Var.Ka;
                if (xw1Var != null && !xw1Var.a()) {
                    a();
                    return lq2.o(this.d, 216);
                }
                a();
                return this.d;
            case 1:
                return zw1Var.x.j();
            default:
                i2 = ((e) zw1Var).currentAccount;
                if (!pfe.d(i2, zw1Var.Ka)) {
                    return lq2.o(zw1Var.getThemedColor(j6c.X5), 255);
                }
                xw1 xw1Var2 = zw1Var.Ka;
                if (xw1Var2 != null && !xw1Var2.a()) {
                    a();
                    return lq2.o(this.d, 216);
                }
                a();
                return this.d;
        }
    }
}
