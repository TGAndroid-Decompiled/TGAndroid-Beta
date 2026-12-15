package defpackage;
public final class kp8 extends l2c {
    public static final Object j = new Object();
    public final nz6 e;
    public final boolean f;
    public final boolean g;
    public final hz6 h;
    public final long i;

    public kp8(lp8 lp8Var) {
        hz6 hz6Var;
        this.e = lp8Var.u();
        this.f = lp8Var.c0();
        this.g = lp8Var.u0();
        if (lp8Var.P0()) {
            hz6Var = hz6.f;
        } else {
            hz6Var = null;
        }
        this.h = hz6Var;
        this.i = smc.T(lp8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final i2c f(int i, i2c i2cVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        i2cVar.h(obj, obj, 0, this.i, 0L, false);
        return i2cVar;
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
    public final k2c m(int i, k2c k2cVar, long j2) {
        k2cVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        k2cVar.j = false;
        return k2cVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
