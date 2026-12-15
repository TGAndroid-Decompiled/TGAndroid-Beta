package defpackage;
public final class mg6 extends ng6 implements x96 {
    public final aa6 e;
    public final fq7 f;

    public mg6(fq7 fq7Var, aa6 aa6Var, lz7 lz7Var) {
        super(fq7Var, lz7Var);
        this.f = fq7Var;
        this.e = aa6Var;
    }

    @Override
    public final void b(aa6 aa6Var, q96 q96Var) {
        aa6 aa6Var2 = this.e;
        r96 r96Var = aa6Var2.m().b;
        if (r96Var == r96.a) {
            this.f.h(this.a);
            return;
        }
        r96 r96Var2 = null;
        while (r96Var2 != r96Var) {
            a(e());
            r96Var2 = r96Var;
            r96Var = aa6Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(aa6 aa6Var) {
        if (this.e == aa6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(r96.d) >= 0) {
            return true;
        }
        return false;
    }
}
