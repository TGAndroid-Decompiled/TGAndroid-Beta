package defpackage;
public final class il2 implements o9a {
    public final jl2 a;
    public final m9a b;
    public final int c;
    public boolean d;
    public final jl2 e;

    public il2(jl2 jl2Var, jl2 jl2Var2, m9a m9aVar, int i) {
        this.e = jl2Var;
        this.a = jl2Var2;
        this.b = m9aVar;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    @Override
    public final int b(bb4 bb4Var, xd3 xd3Var, int i) {
        jl2 jl2Var = this.e;
        if (!jl2Var.A()) {
            li0 li0Var = jl2Var.P;
            m9a m9aVar = this.b;
            if (li0Var != null && li0Var.d(this.c + 1) <= m9aVar.v()) {
                return -3;
            }
            c();
            return m9aVar.F(bb4Var, xd3Var, i, jl2Var.V);
        }
        return -3;
    }

    public final void c() {
        if (!this.d) {
            jl2 jl2Var = this.e;
            lq lqVar = jl2Var.h;
            int[] iArr = jl2Var.b;
            int i = this.c;
            lqVar.j(iArr[i], jl2Var.c[i], 0, null, jl2Var.N);
            this.d = true;
        }
    }

    @Override
    public final boolean k() {
        jl2 jl2Var = this.e;
        if (!jl2Var.A() && this.b.A(jl2Var.V)) {
            return true;
        }
        return false;
    }

    @Override
    public final int p(long j) {
        jl2 jl2Var = this.e;
        if (jl2Var.A()) {
            return 0;
        }
        boolean z = jl2Var.V;
        m9a m9aVar = this.b;
        int x = m9aVar.x(j, z);
        li0 li0Var = jl2Var.P;
        if (li0Var != null) {
            x = Math.min(x, li0Var.d(this.c + 1) - m9aVar.v());
        }
        m9aVar.L(x);
        if (x > 0) {
            c();
        }
        return x;
    }

    @Override
    public final void g() {
    }
}
