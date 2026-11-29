package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class k79 extends j79 {
    public final m79 g0;

    public k79(m79 m79Var, j79 j79Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(j79Var, m79Var.l, m79Var.w, reactionCount, z, m79Var.y);
        this.g0 = m79Var;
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
        m79 m79Var = this.g0;
        int e1 = m79Var.x.e1();
        long c1 = m79Var.x.c1();
        h79 h79Var = h79.B;
        if (h79Var != null) {
            int i = h79Var.a;
            if (i == 2 || i == 0) {
                long j = h79Var.o;
                if (((j != 0 && c1 == j) || e1 == h79Var.n) && h79Var.p.equals(this.r)) {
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
