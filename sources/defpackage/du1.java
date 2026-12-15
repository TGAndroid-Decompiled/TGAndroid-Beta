package defpackage;

import org.telegram.tgnet.TLRPC;
public final class du1 extends ol8 {
    public final xa7 a;
    public final qu6 b;
    public final gw1 c;

    public du1(gw1 gw1Var, xa7 xa7Var, qu6 qu6Var) {
        this.c = gw1Var;
        this.a = xa7Var;
        this.b = qu6Var;
    }

    @Override
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        gw1 gw1Var = this.c;
        if (gw1Var.H5 != this.a) {
            return;
        }
        qu6 qu6Var = this.b;
        if (!qu6Var.w && !qu6Var.v && !qu6Var.u && qocVar == null) {
            gw1Var.a0.v0();
        } else {
            gw1Var.I(qu6Var, qocVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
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
    public final xa7 V() {
        xa7 xa7Var = this.c.H5;
        xa7 xa7Var2 = this.a;
        if (xa7Var == xa7Var2) {
            return xa7Var2;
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
