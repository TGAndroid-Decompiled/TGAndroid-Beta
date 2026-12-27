package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class im9 extends hm9 {
    public final km9 g0;

    public im9(km9 km9Var, hm9 hm9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(hm9Var, km9Var.l, km9Var.w, reactionCount, z, km9Var.y);
        this.g0 = km9Var;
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
    public final gra l() {
        return this.g0.K;
    }

    @Override
    public final boolean m() {
        return this.g0.x.a4();
    }

    @Override
    public final boolean n() {
        km9 km9Var = this.g0;
        int i1 = km9Var.x.i1();
        long g1 = km9Var.x.g1();
        fm9 fm9Var = fm9.B;
        if (fm9Var != null) {
            int i = fm9Var.a;
            if (i == 2 || i == 0) {
                long j = fm9Var.o;
                if (((j != 0 && g1 == j) || i1 == fm9Var.n) && fm9Var.p.equals(this.r)) {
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
