package defpackage;
public final class ar8 extends y4c {
    public static final Object j = new Object();
    public final p07 e;
    public final boolean f;
    public final boolean g;
    public final j07 h;
    public final long i;

    public ar8(br8 br8Var) {
        j07 j07Var;
        this.e = br8Var.u();
        this.f = br8Var.c0();
        this.g = br8Var.u0();
        if (br8Var.P0()) {
            j07Var = j07.f;
        } else {
            j07Var = null;
        }
        this.h = j07Var;
        this.i = spc.T(br8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final v4c f(int i, v4c v4cVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        v4cVar.h(obj, obj, 0, this.i, 0L, false);
        return v4cVar;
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
    public final x4c m(int i, x4c x4cVar, long j2) {
        x4cVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        x4cVar.j = false;
        return x4cVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
