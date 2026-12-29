package defpackage;
public final class rq8 extends dqe {
    public static final Object j = new Object();
    public final u07 e;
    public final boolean f;
    public final boolean g;
    public final o07 h;
    public final long i;

    public rq8(sq8 sq8Var) {
        o07 o07Var;
        this.e = sq8Var.u();
        this.f = sq8Var.c0();
        this.g = sq8Var.u0();
        if (sq8Var.P0()) {
            o07Var = o07.f;
        } else {
            o07Var = null;
        }
        this.h = o07Var;
        this.i = lbf.X(sq8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final aqe f(int i, aqe aqeVar, boolean z) {
        fa faVar = fa.c;
        Object obj = j;
        aqeVar.h(obj, obj, 0, this.i, 0L, false);
        return aqeVar;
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
    public final cqe m(int i, cqe cqeVar, long j2) {
        cqeVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        cqeVar.j = false;
        return cqeVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
