package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class uf9 extends tf9 {
    public final wf9 g0;

    public uf9(wf9 wf9Var, tf9 tf9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(tf9Var, wf9Var.l, wf9Var.w, reactionCount, z, wf9Var.y);
        this.g0 = wf9Var;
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
    public final wja l() {
        return this.g0.K;
    }

    @Override
    public final boolean m() {
        return this.g0.x.Y3();
    }

    @Override
    public final boolean n() {
        wf9 wf9Var = this.g0;
        int i1 = wf9Var.x.i1();
        long g1 = wf9Var.x.g1();
        rf9 rf9Var = rf9.B;
        if (rf9Var != null) {
            int i = rf9Var.a;
            if (i == 2 || i == 0) {
                long j = rf9Var.o;
                if (((j != 0 && g1 == j) || i1 == rf9Var.n) && rf9Var.p.equals(this.r)) {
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
