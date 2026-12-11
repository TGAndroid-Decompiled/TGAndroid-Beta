package defpackage;

import org.telegram.tgnet.TLRPC;
public final class du1 extends nk8 {
    public final ca7 a;
    public final vt6 b;
    public final hw1 c;

    public du1(hw1 hw1Var, ca7 ca7Var, vt6 vt6Var) {
        this.c = hw1Var;
        this.a = ca7Var;
        this.b = vt6Var;
    }

    @Override
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        hw1 hw1Var = this.c;
        if (hw1Var.H5 != this.a) {
            return;
        }
        vt6 vt6Var = this.b;
        if (!vt6Var.w && !vt6Var.v && !vt6Var.u && wmcVar == null) {
            hw1Var.a0.v0();
        } else {
            hw1Var.H(vt6Var, wmcVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.d7(this.a, null, i, z, true);
    }

    @Override
    public final boolean P() {
        hw1 hw1Var = this.c;
        if (hw1Var.a0 != null && hw1Var.Y7()) {
            hw1Var.a0.V();
            return true;
        }
        return false;
    }

    @Override
    public final ca7 V() {
        ca7 ca7Var = this.c.H5;
        ca7 ca7Var2 = this.a;
        if (ca7Var == ca7Var2) {
            return ca7Var2;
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
