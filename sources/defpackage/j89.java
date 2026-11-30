package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class j89 extends i89 {
    public final l89 g0;

    public j89(l89 l89Var, i89 i89Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(i89Var, l89Var.l, l89Var.w, reactionCount, z, l89Var.y);
        this.g0 = l89Var;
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
        l89 l89Var = this.g0;
        int e1 = l89Var.x.e1();
        long c1 = l89Var.x.c1();
        g89 g89Var = g89.B;
        if (g89Var != null) {
            int i = g89Var.a;
            if (i == 2 || i == 0) {
                long j = g89Var.o;
                if (((j != 0 && c1 == j) || e1 == g89Var.n) && g89Var.p.equals(this.r)) {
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
