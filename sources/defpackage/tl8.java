package defpackage;
public final class tl8 extends wxb {
    public static final Object j = new Object();
    public final dx6 e;
    public final boolean f;
    public final boolean g;
    public final xw6 h;
    public final long i;

    public tl8(ul8 ul8Var) {
        xw6 xw6Var;
        this.e = ul8Var.u();
        this.f = ul8Var.c0();
        this.g = ul8Var.u0();
        if (ul8Var.P0()) {
            xw6Var = xw6.f;
        } else {
            xw6Var = null;
        }
        this.h = xw6Var;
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
    public final txb f(int i, txb txbVar, boolean z) {
        ea eaVar = ea.c;
        Object obj = j;
        txbVar.h(obj, obj, 0, this.i, 0L, false);
        return txbVar;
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
    public final vxb m(int i, vxb vxbVar, long j2) {
        vxbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        vxbVar.j = false;
        return vxbVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
