package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class rc9 extends qc9 {
    public final tc9 g0;

    public rc9(tc9 tc9Var, qc9 qc9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(qc9Var, tc9Var.l, tc9Var.w, reactionCount, z, tc9Var.y);
        this.g0 = tc9Var;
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
        tc9 tc9Var = this.g0;
        int f1 = tc9Var.x.f1();
        long d1 = tc9Var.x.d1();
        oc9 oc9Var = oc9.B;
        if (oc9Var != null) {
            int i = oc9Var.a;
            if (i == 2 || i == 0) {
                long j = oc9Var.o;
                if (((j != 0 && d1 == j) || f1 == oc9Var.n) && oc9Var.p.equals(this.r)) {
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
