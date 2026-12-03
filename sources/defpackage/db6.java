package defpackage;
public final class db6 extends y1 {
    public final bb6 a;
    public boolean b;
    public int c;

    public db6(bb6 bb6Var) {
        this.a = bb6Var;
    }

    @Override
    public final boolean b(fl0 fl0Var) {
        if (!(fl0Var instanceof ib6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final fl0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final im2 h(or3 or3Var) {
        if (or3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return im2.a(or3Var.b);
    }
}
