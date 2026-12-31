package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class o99 extends n99 {
    public final q99 g0;

    public o99(q99 q99Var, n99 n99Var, rqc rqcVar, boolean z) {
        super(n99Var, q99Var.l, q99Var.w, rqcVar, z, q99Var.y);
        this.g0 = q99Var;
    }

    @Override
    public final float j() {
        return this.g0.a;
    }

    @Override
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override
    public final qca l() {
        return this.g0.K;
    }

    @Override
    public final boolean m() {
        return this.g0.x.c4();
    }

    @Override
    public final boolean n() {
        q99 q99Var = this.g0;
        int j1 = q99Var.x.j1();
        long h1 = q99Var.x.h1();
        l99 l99Var = l99.B;
        if (l99Var != null) {
            int i = l99Var.a;
            if (i == 2 || i == 0) {
                long j = l99Var.o;
                if (((j != 0 && h1 == j) || j1 == l99Var.n) && l99Var.p.equals(this.r)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void o() {
        this.g0.E.remove(this.r);
    }
}
