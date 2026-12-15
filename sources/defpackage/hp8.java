package defpackage;
public final class hp8 extends h2c {
    public static final Object j = new Object();
    public final kz6 e;
    public final boolean f;
    public final boolean g;
    public final ez6 h;
    public final long i;

    public hp8(ip8 ip8Var) {
        ez6 ez6Var;
        this.e = ip8Var.u();
        this.f = ip8Var.c0();
        this.g = ip8Var.u0();
        if (ip8Var.P0()) {
            ez6Var = ez6.f;
        } else {
            ez6Var = null;
        }
        this.h = ez6Var;
        this.i = nmc.T(ip8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final e2c f(int i, e2c e2cVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        e2cVar.h(obj, obj, 0, this.i, 0L, false);
        return e2cVar;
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
    public final g2c m(int i, g2c g2cVar, long j2) {
        g2cVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        g2cVar.j = false;
        return g2cVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
