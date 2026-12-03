package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class da9 extends ca9 {
    public final fa9 g0;

    public da9(fa9 fa9Var, ca9 ca9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(ca9Var, fa9Var.l, fa9Var.w, reactionCount, z, fa9Var.y);
        this.g0 = fa9Var;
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
        return this.g0.x.O3();
    }

    @Override
    public final boolean m() {
        fa9 fa9Var = this.g0;
        int e1 = fa9Var.x.e1();
        long c1 = fa9Var.x.c1();
        aa9 aa9Var = aa9.B;
        if (aa9Var != null) {
            int i = aa9Var.a;
            if (i == 2 || i == 0) {
                long j = aa9Var.o;
                if (((j != 0 && c1 == j) || e1 == aa9Var.n) && aa9Var.p.equals(this.r)) {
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
