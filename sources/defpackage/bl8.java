package defpackage;
public final class bl8 extends cxb {
    public static final Object j = new Object();
    public final jw6 e;
    public final boolean f;
    public final boolean g;
    public final dw6 h;
    public final long i;

    public bl8(cl8 cl8Var) {
        dw6 dw6Var;
        this.e = cl8Var.u();
        this.f = cl8Var.c0();
        this.g = cl8Var.u0();
        if (cl8Var.P0()) {
            dw6Var = dw6.f;
        } else {
            dw6Var = null;
        }
        this.h = dw6Var;
        this.i = jhc.T(cl8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final zwb f(int i, zwb zwbVar, boolean z) {
        da daVar = da.c;
        Object obj = j;
        zwbVar.h(obj, obj, 0, this.i, 0L, false);
        return zwbVar;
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
    public final bxb m(int i, bxb bxbVar, long j2) {
        bxbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        bxbVar.j = false;
        return bxbVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
