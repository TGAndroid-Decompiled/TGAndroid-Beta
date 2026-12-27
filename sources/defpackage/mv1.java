package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mv1 extends st8 {
    public final vh7 a;
    public final t17 b;
    public final rx1 c;

    public mv1(rx1 rx1Var, vh7 vh7Var, t17 t17Var) {
        this.c = rx1Var;
        this.a = vh7Var;
        this.b = t17Var;
    }

    @Override
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        rx1 rx1Var = this.c;
        if (rx1Var.M5 != this.a) {
            return;
        }
        t17 t17Var = this.b;
        if (!t17Var.w && !t17Var.v && !t17Var.u && sjeVar == null) {
            rx1Var.e0.x0();
        } else {
            rx1Var.K(t17Var, sjeVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.m7(this.a, null, i, z, true);
    }

    @Override
    public final boolean P() {
        rx1 rx1Var = this.c;
        if (rx1Var.e0 != null && rx1Var.g8()) {
            rx1Var.e0.W();
            return true;
        }
        return false;
    }

    @Override
    public final vh7 V() {
        vh7 vh7Var = this.c.M5;
        vh7 vh7Var2 = this.a;
        if (vh7Var == vh7Var2) {
            return vh7Var2;
        }
        return null;
    }

    @Override
    public final void f(CharSequence charSequence) {
        this.c.e0.W1(charSequence, false);
    }

    @Override
    public final boolean h() {
        return false;
    }
}
