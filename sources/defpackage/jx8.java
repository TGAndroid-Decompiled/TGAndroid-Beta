package defpackage;
public final class jx8 extends awd {
    public static final Object j = new Object();
    public final l67 e;
    public final boolean f;
    public final boolean g;
    public final f67 h;
    public final long i;

    public jx8(kx8 kx8Var) {
        f67 f67Var;
        this.e = kx8Var.u();
        this.f = kx8Var.c0();
        this.g = kx8Var.u0();
        if (kx8Var.P0()) {
            f67Var = f67.f;
        } else {
            f67Var = null;
        }
        this.h = f67Var;
        this.i = ghe.X(kx8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final xvd f(int i, xvd xvdVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        xvdVar.h(obj, obj, 0, this.i, 0L, false);
        return xvdVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        return j;
    }

    @Override
    public final zvd m(int i, zvd zvdVar, long j2) {
        zvdVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        zvdVar.j = false;
        return zvdVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
