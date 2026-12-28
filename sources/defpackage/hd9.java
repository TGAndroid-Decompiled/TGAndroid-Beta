package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class hd9 extends gd9 {
    public final jd9 g0;

    public hd9(jd9 jd9Var, gd9 gd9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(gd9Var, jd9Var.l, jd9Var.w, reactionCount, z, jd9Var.y);
        this.g0 = jd9Var;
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
    public final dha l() {
        return this.g0.K;
    }

    @Override
    public final boolean m() {
        return this.g0.x.b4();
    }

    @Override
    public final boolean n() {
        jd9 jd9Var = this.g0;
        int j1 = jd9Var.x.j1();
        long h1 = jd9Var.x.h1();
        ed9 ed9Var = ed9.B;
        if (ed9Var != null) {
            int i = ed9Var.a;
            if (i == 2 || i == 0) {
                long j = ed9Var.o;
                if (((j != 0 && h1 == j) || j1 == ed9Var.n) && ed9Var.p.equals(this.r)) {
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
