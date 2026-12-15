package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class td9 extends sd9 {
    public final vd9 g0;

    public td9(vd9 vd9Var, sd9 sd9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(sd9Var, vd9Var.l, vd9Var.w, reactionCount, z, vd9Var.y);
        this.g0 = vd9Var;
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
    public final uha l() {
        return this.g0.K;
    }

    @Override
    public final boolean m() {
        return this.g0.x.Q3();
    }

    @Override
    public final boolean n() {
        vd9 vd9Var = this.g0;
        int f1 = vd9Var.x.f1();
        long d1 = vd9Var.x.d1();
        qd9 qd9Var = qd9.B;
        if (qd9Var != null) {
            int i = qd9Var.a;
            if (i == 2 || i == 0) {
                long j = qd9Var.o;
                if (((j != 0 && d1 == j) || f1 == qd9Var.n) && qd9Var.p.equals(this.r)) {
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
