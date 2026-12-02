package defpackage;
public final class cb6 extends y1 {
    public final ab6 a;
    public boolean b;
    public int c;

    public cb6(ab6 ab6Var) {
        this.a = ab6Var;
    }

    @Override
    public final boolean b(el0 el0Var) {
        if (!(el0Var instanceof hb6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final el0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final hm2 h(nr3 nr3Var) {
        if (nr3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return hm2.a(nr3Var.b);
    }
}
