package defpackage;
public final class dl8 extends exb {
    public static final Object j = new Object();
    public final iw6 e;
    public final boolean f;
    public final boolean g;
    public final cw6 h;
    public final long i;

    public dl8(el8 el8Var) {
        cw6 cw6Var;
        this.e = el8Var.u();
        this.f = el8Var.c0();
        this.g = el8Var.u0();
        if (el8Var.P0()) {
            cw6Var = cw6.f;
        } else {
            cw6Var = null;
        }
        this.h = cw6Var;
        this.i = mhc.T(el8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final bxb f(int i, bxb bxbVar, boolean z) {
        da daVar = da.c;
        Object obj = j;
        bxbVar.h(obj, obj, 0, this.i, 0L, false);
        return bxbVar;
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
    public final dxb m(int i, dxb dxbVar, long j2) {
        dxbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        dxbVar.j = false;
        return dxbVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
