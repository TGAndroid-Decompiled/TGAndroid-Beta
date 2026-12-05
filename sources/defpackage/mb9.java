package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class mb9 extends lb9 {
    public final ob9 g0;

    public mb9(ob9 ob9Var, lb9 lb9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(lb9Var, ob9Var.l, ob9Var.w, reactionCount, z, ob9Var.y);
        this.g0 = ob9Var;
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
        ob9 ob9Var = this.g0;
        int f1 = ob9Var.x.f1();
        long d1 = ob9Var.x.d1();
        jb9 jb9Var = jb9.B;
        if (jb9Var != null) {
            int i = jb9Var.a;
            if (i == 2 || i == 0) {
                long j = jb9Var.o;
                if (((j != 0 && d1 == j) || f1 == jb9Var.n) && jb9Var.p.equals(this.r)) {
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
