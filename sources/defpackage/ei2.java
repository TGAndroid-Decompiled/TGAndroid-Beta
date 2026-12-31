package defpackage;
public final class ei2 implements ax9 {
    public final fi2 a;
    public final yw9 b;
    public final int c;
    public boolean d;
    public final fi2 e;

    public ei2(fi2 fi2Var, fi2 fi2Var2, yw9 yw9Var, int i) {
        this.e = fi2Var;
        this.a = fi2Var2;
        this.b = yw9Var;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        if (!this.d) {
            fi2 fi2Var = this.e;
            yq yqVar = fi2Var.h;
            int[] iArr = fi2Var.b;
            int i = this.c;
            yqVar.j(iArr[i], fi2Var.c[i], 0, null, fi2Var.N);
            this.d = true;
        }
    }

    @Override
    public final boolean j() {
        fi2 fi2Var = this.e;
        if (!fi2Var.z() && this.b.A(fi2Var.V)) {
            return true;
        }
        return false;
    }

    @Override
    public final int n(long j) {
        fi2 fi2Var = this.e;
        if (fi2Var.z()) {
            return 0;
        }
        boolean z = fi2Var.V;
        yw9 yw9Var = this.b;
        int x = yw9Var.x(j, z);
        ji0 ji0Var = fi2Var.P;
        if (ji0Var != null) {
            x = Math.min(x, ji0Var.e(this.c + 1) - yw9Var.v());
        }
        yw9Var.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override
    public final int p(oj3 oj3Var, ia3 ia3Var, int i) {
        fi2 fi2Var = this.e;
        if (!fi2Var.z()) {
            ji0 ji0Var = fi2Var.P;
            yw9 yw9Var = this.b;
            if (ji0Var != null && ji0Var.e(this.c + 1) <= yw9Var.v()) {
                return -3;
            }
            b();
            return yw9Var.F(oj3Var, ia3Var, i, fi2Var.V);
        }
        return -3;
    }

    @Override
    public final void c() {
    }
}
