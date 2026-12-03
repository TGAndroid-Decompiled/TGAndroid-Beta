package defpackage;
public final class lj2 implements ky9 {
    public final mj2 a;
    public final iy9 b;
    public final int c;
    public boolean d;
    public final mj2 e;

    public lj2(mj2 mj2Var, mj2 mj2Var2, iy9 iy9Var, int i) {
        this.e = mj2Var;
        this.a = mj2Var2;
        this.b = iy9Var;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        if (!this.d) {
            mj2 mj2Var = this.e;
            xp xpVar = mj2Var.h;
            int[] iArr = mj2Var.b;
            int i = this.c;
            xpVar.i(iArr[i], mj2Var.c[i], 0, null, mj2Var.K);
            this.d = true;
        }
    }

    @Override
    public final boolean i() {
        mj2 mj2Var = this.e;
        if (!mj2Var.y() && this.b.A(mj2Var.S)) {
            return true;
        }
        return false;
    }

    @Override
    public final int m(long j) {
        mj2 mj2Var = this.e;
        if (mj2Var.y()) {
            return 0;
        }
        boolean z = mj2Var.S;
        iy9 iy9Var = this.b;
        int x = iy9Var.x(j, z);
        oh0 oh0Var = mj2Var.M;
        if (oh0Var != null) {
            x = Math.min(x, oh0Var.d(this.c + 1) - iy9Var.v());
        }
        iy9Var.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override
    public final int p(em4 em4Var, sb3 sb3Var, int i) {
        mj2 mj2Var = this.e;
        if (!mj2Var.y()) {
            oh0 oh0Var = mj2Var.M;
            iy9 iy9Var = this.b;
            if (oh0Var != null && oh0Var.d(this.c + 1) <= iy9Var.v()) {
                return -3;
            }
            b();
            return iy9Var.F(em4Var, sb3Var, i, mj2Var.S);
        }
        return -3;
    }

    @Override
    public final void g() {
    }
}
