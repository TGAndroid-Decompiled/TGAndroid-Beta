package defpackage;
public final class an8 extends nzb {
    public static final Object j = new Object();
    public final nx6 e;
    public final boolean f;
    public final boolean g;
    public final hx6 h;
    public final long i;

    public an8(bn8 bn8Var) {
        hx6 hx6Var;
        this.e = bn8Var.u();
        this.f = bn8Var.c0();
        this.g = bn8Var.u0();
        if (bn8Var.P0()) {
            hx6Var = hx6.f;
        } else {
            hx6Var = null;
        }
        this.h = hx6Var;
        this.i = wjc.T(bn8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final kzb f(int i, kzb kzbVar, boolean z) {
        ea eaVar = ea.c;
        Object obj = j;
        kzbVar.h(obj, obj, 0, this.i, 0L, false);
        return kzbVar;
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
    public final mzb m(int i, mzb mzbVar, long j2) {
        mzbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        mzbVar.j = false;
        return mzbVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
