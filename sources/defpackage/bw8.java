package defpackage;
public final class bw8 extends uac {
    public static final Object j = new Object();
    public final g57 e;
    public final boolean f;
    public final boolean g;
    public final a57 h;
    public final long i;

    public bw8(cw8 cw8Var) {
        a57 a57Var;
        this.e = cw8Var.u();
        this.f = cw8Var.c0();
        this.g = cw8Var.u0();
        if (cw8Var.P0()) {
            a57Var = a57.f;
        } else {
            a57Var = null;
        }
        this.h = a57Var;
        this.i = ovc.X(cw8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final rac f(int i, rac racVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        racVar.h(obj, obj, 0, this.i, 0L, false);
        return racVar;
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
    public final tac m(int i, tac tacVar, long j2) {
        tacVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        tacVar.j = false;
        return tacVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
