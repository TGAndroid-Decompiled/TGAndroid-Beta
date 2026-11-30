package defpackage;
public final class pi8 extends qub {
    public static final Object j = new Object();
    public final ju6 e;
    public final boolean f;
    public final boolean g;
    public final du6 h;
    public final long i;

    public pi8(qi8 qi8Var) {
        du6 du6Var;
        this.e = qi8Var.u();
        this.f = qi8Var.c0();
        this.g = qi8Var.u0();
        if (qi8Var.P0()) {
            du6Var = du6.f;
        } else {
            du6Var = null;
        }
        this.h = du6Var;
        this.i = xec.T(qi8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final nub f(int i, nub nubVar, boolean z) {
        da daVar = da.c;
        Object obj = j;
        nubVar.h(obj, obj, 0, this.i, 0L, false);
        return nubVar;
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
    public final pub m(int i, pub pubVar, long j2) {
        pubVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        pubVar.j = false;
        return pubVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
