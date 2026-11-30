package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class d79 extends c79 {
    public final f79 g0;

    public d79(f79 f79Var, c79 c79Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(c79Var, f79Var.l, f79Var.w, reactionCount, z, f79Var.y);
        this.g0 = f79Var;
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
        f79 f79Var = this.g0;
        int e1 = f79Var.x.e1();
        long c1 = f79Var.x.c1();
        a79 a79Var = a79.B;
        if (a79Var != null) {
            int i = a79Var.a;
            if (i == 2 || i == 0) {
                long j = a79Var.o;
                if (((j != 0 && c1 == j) || e1 == a79Var.n) && a79Var.p.equals(this.r)) {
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
