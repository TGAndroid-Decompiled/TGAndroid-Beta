package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class n99 extends m99 {
    public final p99 g0;

    public n99(p99 p99Var, m99 m99Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(m99Var, p99Var.l, p99Var.w, reactionCount, z, p99Var.y);
        this.g0 = p99Var;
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
        p99 p99Var = this.g0;
        int e1 = p99Var.x.e1();
        long c1 = p99Var.x.c1();
        k99 k99Var = k99.B;
        if (k99Var != null) {
            int i = k99Var.a;
            if (i == 2 || i == 0) {
                long j = k99Var.o;
                if (((j != 0 && c1 == j) || e1 == k99Var.n) && k99Var.p.equals(this.r)) {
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
