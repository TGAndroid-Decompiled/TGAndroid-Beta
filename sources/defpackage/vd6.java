package defpackage;
public final class vd6 extends y1 {
    public final td6 a;
    public boolean b;
    public int c;

    public vd6(td6 td6Var) {
        this.a = td6Var;
    }

    @Override
    public final boolean b(rl0 rl0Var) {
        if (!(rl0Var instanceof ae6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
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
        if (ms3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return cn2.a(ms3Var.b);
    }
}
