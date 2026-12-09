package defpackage;
public final class oo8 extends o0c {
    public static final Object j = new Object();
    public final yy6 e;
    public final boolean f;
    public final boolean g;
    public final sy6 h;
    public final long i;

    public oo8(po8 po8Var) {
        sy6 sy6Var;
        this.e = po8Var.u();
        this.f = po8Var.c0();
        this.g = po8Var.u0();
        if (po8Var.P0()) {
            sy6Var = sy6.f;
        } else {
            sy6Var = null;
        }
        this.h = sy6Var;
        this.i = wkc.T(po8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final l0c f(int i, l0c l0cVar, boolean z) {
        ga gaVar = ga.c;
        Object obj = j;
        l0cVar.h(obj, obj, 0, this.i, 0L, false);
        return l0cVar;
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
    public final n0c m(int i, n0c n0cVar, long j2) {
        n0cVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        n0cVar.j = false;
        return n0cVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
