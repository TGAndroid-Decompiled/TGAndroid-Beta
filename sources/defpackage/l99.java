package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class l99 extends k99 {
    public final n99 g0;

    public l99(n99 n99Var, k99 k99Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(k99Var, n99Var.l, n99Var.w, reactionCount, z, n99Var.y);
        this.g0 = n99Var;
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
        n99 n99Var = this.g0;
        int e1 = n99Var.x.e1();
        long c1 = n99Var.x.c1();
        i99 i99Var = i99.B;
        if (i99Var != null) {
            int i = i99Var.a;
            if (i == 2 || i == 0) {
                long j = i99Var.o;
                if (((j != 0 && c1 == j) || e1 == i99Var.n) && i99Var.p.equals(this.r)) {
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
