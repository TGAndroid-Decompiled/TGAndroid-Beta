package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class fa9 extends ea9 {
    public final ha9 g0;

    public fa9(ha9 ha9Var, ea9 ea9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(ea9Var, ha9Var.l, ha9Var.w, reactionCount, z, ha9Var.y);
        this.g0 = ha9Var;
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
        return this.g0.x.P3();
    }

    @Override
    public final boolean m() {
        ha9 ha9Var = this.g0;
        int f1 = ha9Var.x.f1();
        long d1 = ha9Var.x.d1();
        ca9 ca9Var = ca9.B;
        if (ca9Var != null) {
            int i = ca9Var.a;
            if (i == 2 || i == 0) {
                long j = ca9Var.o;
                if (((j != 0 && d1 == j) || f1 == ca9Var.n) && ca9Var.p.equals(this.r)) {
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
