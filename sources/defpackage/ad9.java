package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ad9 extends zc9 {
    public final cd9 g0;

    public ad9(cd9 cd9Var, zc9 zc9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(zc9Var, cd9Var.l, cd9Var.w, reactionCount, z, cd9Var.y);
        this.g0 = cd9Var;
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
        cd9 cd9Var = this.g0;
        int f1 = cd9Var.x.f1();
        long d1 = cd9Var.x.d1();
        xc9 xc9Var = xc9.B;
        if (xc9Var != null) {
            int i = xc9Var.a;
            if (i == 2 || i == 0) {
                long j = xc9Var.o;
                if (((j != 0 && d1 == j) || f1 == xc9Var.n) && xc9Var.p.equals(this.r)) {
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
