package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vu1 extends js8 {
    public final ug7 a;
    public final p07 b;
    public final zw1 c;

    public vu1(zw1 zw1Var, ug7 ug7Var, p07 p07Var) {
        this.c = zw1Var;
        this.a = ug7Var;
        this.b = p07Var;
    }

    @Override
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        zw1 zw1Var = this.c;
        if (zw1Var.K5 != this.a) {
            return;
        }
        p07 p07Var = this.b;
        if (!p07Var.w && !p07Var.v && !p07Var.u && bycVar == null) {
            zw1Var.d0.v0();
        } else {
            zw1Var.K(p07Var, bycVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.i7(this.a, null, i, z, true);
    }

    @Override
    public final boolean P() {
        zw1 zw1Var = this.c;
        if (zw1Var.d0 != null && zw1Var.b8()) {
            zw1Var.d0.V();
            return true;
        }
        return false;
    }

    @Override
    public final ug7 V() {
        ug7 ug7Var = this.c.K5;
        ug7 ug7Var2 = this.a;
        if (ug7Var == ug7Var2) {
            return ug7Var2;
        }
        return null;
    }

    @Override
    public final void f(CharSequence charSequence) {
        this.c.d0.S1(charSequence, false);
    }

    @Override
    public final boolean h() {
        return false;
    }
}
