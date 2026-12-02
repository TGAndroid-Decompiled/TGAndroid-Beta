package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ea9 extends da9 {
    public final ga9 g0;

    public ea9(ga9 ga9Var, da9 da9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(da9Var, ga9Var.l, ga9Var.w, reactionCount, z, ga9Var.y);
        this.g0 = ga9Var;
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
    public final boolean l() {
        return this.g0.x.O3();
    }

    @Override
    public final boolean m() {
        ga9 ga9Var = this.g0;
        int e1 = ga9Var.x.e1();
        long c1 = ga9Var.x.c1();
        ba9 ba9Var = ba9.B;
        if (ba9Var != null) {
            int i = ba9Var.a;
            if (i == 2 || i == 0) {
                long j = ba9Var.o;
                if (((j != 0 && c1 == j) || e1 == ba9Var.n) && ba9Var.p.equals(this.r)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void n() {
        this.g0.E.remove(this.r);
    }
}
