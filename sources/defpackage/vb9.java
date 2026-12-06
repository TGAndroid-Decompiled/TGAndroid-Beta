package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class vb9 extends ub9 {
    public final xb9 g0;

    public vb9(xb9 xb9Var, ub9 ub9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(ub9Var, xb9Var.l, xb9Var.w, reactionCount, z, xb9Var.y);
        this.g0 = xb9Var;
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
        xb9 xb9Var = this.g0;
        int f1 = xb9Var.x.f1();
        long d1 = xb9Var.x.d1();
        sb9 sb9Var = sb9.B;
        if (sb9Var != null) {
            int i = sb9Var.a;
            if (i == 2 || i == 0) {
                long j = sb9Var.o;
                if (((j != 0 && d1 == j) || f1 == sb9Var.n) && sb9Var.p.equals(this.r)) {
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
