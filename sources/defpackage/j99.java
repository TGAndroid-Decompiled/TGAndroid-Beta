package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class j99 extends i99 {
    public final l99 g0;

    public j99(l99 l99Var, i99 i99Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(i99Var, l99Var.l, l99Var.w, reactionCount, z, l99Var.y);
        this.g0 = l99Var;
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
        l99 l99Var = this.g0;
        int e1 = l99Var.x.e1();
        long c1 = l99Var.x.c1();
        g99 g99Var = g99.B;
        if (g99Var != null) {
            int i = g99Var.a;
            if (i == 2 || i == 0) {
                long j = g99Var.o;
                if (((j != 0 && c1 == j) || e1 == g99Var.n) && g99Var.p.equals(this.r)) {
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
