package defpackage;
public final class je6 extends y1 {
    public final he6 a;
    public boolean b;
    public int c;

    public je6(he6 he6Var) {
        this.a = he6Var;
    }

    @Override
    public final boolean b(ql0 ql0Var) {
        if (!(ql0Var instanceof oe6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final ql0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final an2 h(ps3 ps3Var) {
        if (ps3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return an2.a(ps3Var.b);
    }
}
