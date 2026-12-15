package defpackage;
public final class ip8 extends j2c {
    public static final Object j = new Object();
    public final lz6 e;
    public final boolean f;
    public final boolean g;
    public final fz6 h;
    public final long i;

    public ip8(jp8 jp8Var) {
        fz6 fz6Var;
        this.e = jp8Var.u();
        this.f = jp8Var.c0();
        this.g = jp8Var.u0();
        if (jp8Var.P0()) {
            fz6Var = fz6.f;
        } else {
            fz6Var = null;
        }
        this.h = fz6Var;
        this.i = pmc.T(jp8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final g2c f(int i, g2c g2cVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        g2cVar.h(obj, obj, 0, this.i, 0L, false);
        return g2cVar;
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
    public final i2c m(int i, i2c i2cVar, long j2) {
        i2cVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        i2cVar.j = false;
        return i2cVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
