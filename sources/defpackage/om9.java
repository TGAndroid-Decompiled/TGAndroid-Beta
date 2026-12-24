package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class om9 extends nm9 {
    public final qm9 g0;

    public om9(qm9 qm9Var, nm9 nm9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(nm9Var, qm9Var.l, qm9Var.w, reactionCount, z, qm9Var.y);
        this.g0 = qm9Var;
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
    public final ora l() {
        return this.g0.K;
    }

    @Override
    public final boolean m() {
        return this.g0.x.a4();
    }

    @Override
    public final boolean n() {
        qm9 qm9Var = this.g0;
        int i1 = qm9Var.x.i1();
        long g1 = qm9Var.x.g1();
        lm9 lm9Var = lm9.B;
        if (lm9Var != null) {
            int i = lm9Var.a;
            if (i == 2 || i == 0) {
                long j = lm9Var.o;
                if (((j != 0 && g1 == j) || i1 == lm9Var.n) && lm9Var.p.equals(this.r)) {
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
