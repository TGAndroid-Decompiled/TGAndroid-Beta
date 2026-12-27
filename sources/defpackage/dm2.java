package defpackage;
public final class dm2 implements uaa {
    public final em2 a;
    public final saa b;
    public final int c;
    public boolean d;
    public final em2 e;

    public dm2(em2 em2Var, em2 em2Var2, saa saaVar, int i) {
        this.e = em2Var;
        this.a = em2Var2;
        this.b = saaVar;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void c() {
        if (!this.d) {
            em2 em2Var = this.e;
            jr jrVar = em2Var.h;
            int[] iArr = em2Var.b;
            int i = this.c;
            jrVar.j(iArr[i], em2Var.c[i], 0, null, em2Var.N);
            this.d = true;
        }
    }

    @Override
    public final boolean j() {
        em2 em2Var = this.e;
        if (!em2Var.z() && this.b.A(em2Var.V)) {
            return true;
        }
        return false;
    }

    @Override
    public final int n(long j) {
        em2 em2Var = this.e;
        if (em2Var.z()) {
            return 0;
        }
        boolean z = em2Var.V;
        saa saaVar = this.b;
        int x = saaVar.x(j, z);
        ij0 ij0Var = em2Var.P;
        if (ij0Var != null) {
            x = Math.min(x, ij0Var.d(this.c + 1) - saaVar.v());
        }
        saaVar.L(x);
        if (x > 0) {
            c();
        }
        return x;
    }

    @Override
    public final int u(ti4 ti4Var, te3 te3Var, int i) {
        em2 em2Var = this.e;
        if (!em2Var.z()) {
            ij0 ij0Var = em2Var.P;
            saa saaVar = this.b;
            if (ij0Var != null && ij0Var.d(this.c + 1) <= saaVar.v()) {
                return -3;
            }
            c();
            return saaVar.F(ti4Var, te3Var, i, em2Var.V);
        }
        return -3;
    }

    @Override
    public final void b() {
    }
}
