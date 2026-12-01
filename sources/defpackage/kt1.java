package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kt1 extends lh8 {
    public final z77 a;
    public final rr6 b;
    public final ov1 c;

    public kt1(ov1 ov1Var, z77 z77Var, rr6 rr6Var) {
        this.c = ov1Var;
        this.a = z77Var;
        this.b = rr6Var;
    }

    @Override
    public final void L(int i, vjc vjcVar, boolean z, int i2, int i3, boolean z2) {
        ov1 ov1Var = this.c;
        if (ov1Var.H5 != this.a) {
            return;
        }
        rr6 rr6Var = this.b;
        if (!rr6Var.w && !rr6Var.v && !rr6Var.u && vjcVar == null) {
            ov1Var.a0.w0();
        } else {
            ov1Var.H(rr6Var, vjcVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.c7(this.a, null, i, z, true);
    }

    @Override
    public final boolean P() {
        ov1 ov1Var = this.c;
        if (ov1Var.a0 != null && ov1Var.X7()) {
            ov1Var.a0.V();
            return true;
        }
        return false;
    }

    @Override
    public final z77 V() {
        z77 z77Var = this.c.H5;
        z77 z77Var2 = this.a;
        if (z77Var == z77Var2) {
            return z77Var2;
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
