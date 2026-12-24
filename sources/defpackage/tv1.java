package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tv1 extends wt8 {
    public final fi7 a;
    public final a27 b;
    public final yx1 c;

    public tv1(yx1 yx1Var, fi7 fi7Var, a27 a27Var) {
        this.c = yx1Var;
        this.a = fi7Var;
        this.b = a27Var;
    }

    @Override
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        yx1 yx1Var = this.c;
        if (yx1Var.L5 != this.a) {
            return;
        }
        a27 a27Var = this.b;
        if (!a27Var.w && !a27Var.v && !a27Var.u && n0dVar == null) {
            yx1Var.e0.x0();
        } else {
            yx1Var.L(a27Var, n0dVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.j7(this.a, null, i, z, true);
    }

    @Override
    public final boolean P() {
        yx1 yx1Var = this.c;
        if (yx1Var.e0 != null && yx1Var.c8()) {
            yx1Var.e0.W();
            return true;
        }
        return false;
    }

    @Override
    public final fi7 V() {
        fi7 fi7Var = this.c.L5;
        fi7 fi7Var2 = this.a;
        if (fi7Var == fi7Var2) {
            return fi7Var2;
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
