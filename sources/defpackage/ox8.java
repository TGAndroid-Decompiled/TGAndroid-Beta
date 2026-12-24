package defpackage;
public final class ox8 extends wcc {
    public static final Object j = new Object();
    public final s67 e;
    public final boolean f;
    public final boolean g;
    public final m67 h;
    public final long i;

    public ox8(px8 px8Var) {
        m67 m67Var;
        this.e = px8Var.u();
        this.f = px8Var.c0();
        this.g = px8Var.u0();
        if (px8Var.P0()) {
            m67Var = m67.f;
        } else {
            m67Var = null;
        }
        this.h = m67Var;
        this.i = ayc.X(px8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final tcc f(int i, tcc tccVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        tccVar.h(obj, obj, 0, this.i, 0L, false);
        return tccVar;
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
    public final vcc m(int i, vcc vccVar, long j2) {
        vccVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        vccVar.j = false;
        return vccVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
