package defpackage;
public final class be6 extends y1 {
    public final ae6 a = new sp6();
    public final int b;
    public boolean c;

    public be6(int i) {
        this.b = i;
    }

    @Override
    public final boolean b(rl0 rl0Var) {
        if (this.c) {
            rl0 rl0Var2 = (rl0) ((sp6) this.a.b);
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
    public final cn2 h(ms3 ms3Var) {
        boolean z = false;
        if (ms3Var.h) {
            if (((sp6) this.a.c) != null) {
                rl0 e = ms3Var.h().e();
                this.c = ((e instanceof p68) || (e instanceof ae6)) ? true : true;
                return cn2.a(ms3Var.e);
            }
            return null;
        }
        int i = ms3Var.g;
        int i2 = this.b;
        if (i >= i2) {
            return new cn2(-1, ms3Var.c + i2, false);
        }
        return null;
    }
}
