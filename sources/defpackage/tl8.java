package defpackage;
public final class tl8 extends xxb {
    public static final Object j = new Object();
    public final cx6 e;
    public final boolean f;
    public final boolean g;
    public final ww6 h;
    public final long i;

    public tl8(ul8 ul8Var) {
        ww6 ww6Var;
        this.e = ul8Var.u();
        this.f = ul8Var.c0();
        this.g = ul8Var.u0();
        if (ul8Var.P0()) {
            ww6Var = ww6.f;
        } else {
            ww6Var = null;
        }
        this.h = ww6Var;
        this.i = hic.T(ul8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final uxb f(int i, uxb uxbVar, boolean z) {
        ea eaVar = ea.c;
        Object obj = j;
        uxbVar.h(obj, obj, 0, this.i, 0L, false);
        return uxbVar;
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
    public final wxb m(int i, wxb wxbVar, long j2) {
        wxbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        wxbVar.j = false;
        return wxbVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
