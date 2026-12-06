package defpackage;
public final class hn8 extends uzb {
    public static final Object j = new Object();
    public final tx6 e;
    public final boolean f;
    public final boolean g;
    public final nx6 h;
    public final long i;

    public hn8(in8 in8Var) {
        nx6 nx6Var;
        this.e = in8Var.u();
        this.f = in8Var.c0();
        this.g = in8Var.u0();
        if (in8Var.P0()) {
            nx6Var = nx6.f;
        } else {
            nx6Var = null;
        }
        this.h = nx6Var;
        this.i = dkc.T(in8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final rzb f(int i, rzb rzbVar, boolean z) {
        ga gaVar = ga.c;
        Object obj = j;
        rzbVar.h(obj, obj, 0, this.i, 0L, false);
        return rzbVar;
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
    public final tzb m(int i, tzb tzbVar, long j2) {
        tzbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        tzbVar.j = false;
        return tzbVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
