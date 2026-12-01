package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kt1 extends kh8 {
    public final a87 a;
    public final sr6 b;
    public final ov1 c;

    public kt1(ov1 ov1Var, a87 a87Var, sr6 sr6Var) {
        this.c = ov1Var;
        this.a = a87Var;
        this.b = sr6Var;
    }

    @Override
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        ov1 ov1Var = this.c;
        if (ov1Var.H5 != this.a) {
            return;
        }
        sr6 sr6Var = this.b;
        if (!sr6Var.w && !sr6Var.v && !sr6Var.u && sjcVar == null) {
            ov1Var.a0.w0();
        } else {
            ov1Var.G(sr6Var, sjcVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.b7(this.a, null, i, z, true);
    }

    @Override
    public final boolean P() {
        ov1 ov1Var = this.c;
        if (ov1Var.a0 != null && ov1Var.W7()) {
            ov1Var.a0.V();
            return true;
        }
        return false;
    }

    @Override
    public final a87 V() {
        a87 a87Var = this.c.H5;
        a87 a87Var2 = this.a;
        if (a87Var == a87Var2) {
            return a87Var2;
        }
        return null;
    }

    @Override
    public final void f(CharSequence charSequence) {
        this.c.a0.Q1(charSequence, false);
    }

    @Override
    public final boolean h() {
        return false;
    }
}
