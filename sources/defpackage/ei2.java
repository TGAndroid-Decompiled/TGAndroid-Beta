package defpackage;
public final class ei2 implements rw9 {
    public final fi2 a;
    public final pw9 b;
    public final int c;
    public boolean d;
    public final fi2 e;

    public ei2(fi2 fi2Var, fi2 fi2Var2, pw9 pw9Var, int i) {
        this.e = fi2Var;
        this.a = fi2Var2;
        this.b = pw9Var;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        if (!this.d) {
            fi2 fi2Var = this.e;
            kp kpVar = fi2Var.h;
            int[] iArr = fi2Var.b;
            int i = this.c;
            kpVar.i(iArr[i], fi2Var.c[i], 0, null, fi2Var.K);
            this.d = true;
        }
    }

    @Override
    public final int h(ao4 ao4Var, ea3 ea3Var, int i) {
        fi2 fi2Var = this.e;
        if (!fi2Var.y()) {
            pg0 pg0Var = fi2Var.M;
            pw9 pw9Var = this.b;
            if (pg0Var != null && pg0Var.e(this.c + 1) <= pw9Var.v()) {
                return -3;
            }
            b();
            return pw9Var.F(ao4Var, ea3Var, i, fi2Var.S);
        }
        return -3;
    }

    @Override
    public final boolean j() {
        fi2 fi2Var = this.e;
        if (!fi2Var.y() && this.b.A(fi2Var.S)) {
            return true;
        }
        return false;
    }

    @Override
    public final int n(long j) {
        fi2 fi2Var = this.e;
        if (fi2Var.y()) {
            return 0;
        }
        boolean z = fi2Var.S;
        pw9 pw9Var = this.b;
        int x = pw9Var.x(j, z);
        pg0 pg0Var = fi2Var.M;
        if (pg0Var != null) {
            x = Math.min(x, pg0Var.e(this.c + 1) - pw9Var.v());
        }
        pw9Var.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override
    public final void g() {
    }
}
