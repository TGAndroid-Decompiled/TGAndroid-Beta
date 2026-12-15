package defpackage;

import org.telegram.tgnet.TLRPC;
public final class du1 extends rl8 {
    public final ab7 a;
    public final tu6 b;
    public final gw1 c;

    public du1(gw1 gw1Var, ab7 ab7Var, tu6 tu6Var) {
        this.c = gw1Var;
        this.a = ab7Var;
        this.b = tu6Var;
    }

    @Override
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        gw1 gw1Var = this.c;
        if (gw1Var.H5 != this.a) {
            return;
        }
        tu6 tu6Var = this.b;
        if (!tu6Var.w && !tu6Var.v && !tu6Var.u && xocVar == null) {
            gw1Var.a0.v0();
        } else {
            gw1Var.I(tu6Var, xocVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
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
    public final ab7 V() {
        ab7 ab7Var = this.c.H5;
        ab7 ab7Var2 = this.a;
        if (ab7Var == ab7Var2) {
            return ab7Var2;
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
