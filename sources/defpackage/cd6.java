package defpackage;
public final class cd6 extends y1 {
    public final bd6 a = new uo6();
    public final int b;
    public boolean c;

    public cd6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(rl0 rl0Var) {
        if (this.c) {
            rl0 rl0Var2 = (rl0) ((uo6) this.a.b);
            return true;
        }
        return true;
    }

    @Override
    public final rl0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final qm2 h(vr3 vr3Var) {
        boolean z = false;
        if (vr3Var.h) {
            if (((uo6) this.a.c) != null) {
                rl0 e = vr3Var.h().e();
                this.c = ((e instanceof k58) || (e instanceof bd6)) ? true : true;
                return qm2.a(vr3Var.e);
            }
            return null;
        }
        int i = vr3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new qm2(-1, vr3Var.c + i2, false);
        }
        return null;
    }
}
