package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ol9 extends nl9 {
    public final ql9 g0;

    public ol9(ql9 ql9Var, nl9 nl9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(nl9Var, ql9Var.l, ql9Var.w, reactionCount, z, ql9Var.y);
        this.g0 = ql9Var;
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
    public final oqa l() {
        return this.g0.K;
    }

    @Override
    public final boolean m() {
        return this.g0.x.a4();
    }

    @Override
    public final boolean n() {
        ql9 ql9Var = this.g0;
        int i1 = ql9Var.x.i1();
        long g1 = ql9Var.x.g1();
        ll9 ll9Var = ll9.B;
        if (ll9Var != null) {
            int i = ll9Var.a;
            if (i == 2 || i == 0) {
                long j = ll9Var.o;
                if (((j != 0 && g1 == j) || i1 == ll9Var.n) && ll9Var.p.equals(this.r)) {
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
