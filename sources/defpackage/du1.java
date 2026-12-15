package defpackage;

import org.telegram.tgnet.TLRPC;
public final class du1 extends sl8 {
    public final bb7 a;
    public final uu6 b;
    public final gw1 c;

    public du1(gw1 gw1Var, bb7 bb7Var, uu6 uu6Var) {
        this.c = gw1Var;
        this.a = bb7Var;
        this.b = uu6Var;
    }

    @Override
    public final void L(int i, zoc zocVar, boolean z, int i2, int i3, boolean z2) {
        gw1 gw1Var = this.c;
        if (gw1Var.H5 != this.a) {
            return;
        }
        uu6 uu6Var = this.b;
        if (!uu6Var.w && !uu6Var.v && !uu6Var.u && zocVar == null) {
            gw1Var.a0.v0();
        } else {
            gw1Var.I(uu6Var, zocVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.b7(this.a, null, i, z, true);
    }

    @Override
    public final boolean P() {
        gw1 gw1Var = this.c;
        if (gw1Var.a0 != null && gw1Var.U7()) {
            gw1Var.a0.V();
            return true;
        }
        return false;
    }

    @Override
    public final bb7 V() {
        bb7 bb7Var = this.c.H5;
        bb7 bb7Var2 = this.a;
        if (bb7Var == bb7Var2) {
            return bb7Var2;
        }
        return null;
    }

    @Override
    public final void f(CharSequence charSequence) {
        this.c.a0.P1(charSequence, false);
    }

    @Override
    public final boolean h() {
        return false;
    }
}
