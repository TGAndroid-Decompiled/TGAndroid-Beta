package defpackage;
public final class ow8 extends lbc {
    public static final Object j = new Object();
    public final d67 e;
    public final boolean f;
    public final boolean g;
    public final x57 h;
    public final long i;

    public ow8(pw8 pw8Var) {
        x57 x57Var;
        this.e = pw8Var.u();
        this.f = pw8Var.c0();
        this.g = pw8Var.u0();
        if (pw8Var.P0()) {
            x57Var = x57.f;
        } else {
            x57Var = null;
        }
        this.h = x57Var;
        this.i = swc.X(pw8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final ibc f(int i, ibc ibcVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        ibcVar.h(obj, obj, 0, this.i, 0L, false);
        return ibcVar;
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
    public final kbc m(int i, kbc kbcVar, long j2) {
        kbcVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        kbcVar.j = false;
        return kbcVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
