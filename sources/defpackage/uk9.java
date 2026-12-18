package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class uk9 extends tk9 {
    public final wk9 g0;

    public uk9(wk9 wk9Var, tk9 tk9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(tk9Var, wk9Var.l, wk9Var.w, reactionCount, z, wk9Var.y);
        this.g0 = wk9Var;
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
    public final xpa l() {
        return this.g0.K;
    }

    @Override
    public final boolean m() {
        return this.g0.x.T3();
    }

    @Override
    public final boolean n() {
        wk9 wk9Var = this.g0;
        int f1 = wk9Var.x.f1();
        long d1 = wk9Var.x.d1();
        rk9 rk9Var = rk9.B;
        if (rk9Var != null) {
            int i = rk9Var.a;
            if (i == 2 || i == 0) {
                long j = rk9Var.o;
                if (((j != 0 && d1 == j) || f1 == rk9Var.n) && rk9Var.p.equals(this.r)) {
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
