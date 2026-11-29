package defpackage;
public final class ez9 extends eme {
    public final iz9 a;

    public ez9(iz9 iz9Var) {
        this.a = iz9Var;
    }

    @Override
    public final boolean a(int i, int i2) {
        iz9 iz9Var = this.a;
        return ((fz9) iz9Var.n.get(i)).equals(iz9Var.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        iz9 iz9Var = this.a;
        if (((fz9) iz9Var.n.get(i)).a.h == ((fz9) iz9Var.r.get(i2)).a.h) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        return this.a.r.size();
    }

    @Override
    public final int d() {
        return this.a.n.size();
    }
}
