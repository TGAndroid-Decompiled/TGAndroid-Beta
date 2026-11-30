package defpackage;
public final class ua6 extends va6 implements h46 {
    public final k46 e;
    public final al7 f;

    public ua6(al7 al7Var, k46 k46Var, xs7 xs7Var) {
        super(al7Var, xs7Var);
        this.f = al7Var;
        this.e = k46Var;
    }

    @Override
    public final void b(k46 k46Var, a46 a46Var) {
        k46 k46Var2 = this.e;
        b46 b46Var = k46Var2.m().b;
        if (b46Var == b46.a) {
            this.f.h(this.a);
            return;
        }
        b46 b46Var2 = null;
        while (b46Var2 != b46Var) {
            a(e());
            b46Var2 = b46Var;
            b46Var = k46Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(k46 k46Var) {
        if (this.e == k46Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(b46.d) >= 0) {
            return true;
        }
        return false;
    }
}
