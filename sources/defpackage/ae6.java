package defpackage;
public final class ae6 extends y1 {
    public final zd6 a = new rp6();
    public final int b;
    public boolean c;

    public ae6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(rl0 rl0Var) {
        if (this.c) {
            rl0 rl0Var2 = (rl0) ((rp6) this.a.b);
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
    public final cn2 h(ls3 ls3Var) {
        boolean z = false;
        if (ls3Var.h) {
            if (((rp6) this.a.c) != null) {
                rl0 e = ls3Var.h().e();
                this.c = ((e instanceof o68) || (e instanceof zd6)) ? true : true;
                return cn2.a(ls3Var.e);
            }
            return null;
        }
        int i = ls3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new cn2(-1, ls3Var.c + i2, false);
        }
        return null;
    }
}
