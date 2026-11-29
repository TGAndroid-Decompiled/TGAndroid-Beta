package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class gz9 extends j79 {
    public final hz9 g0;

    public gz9(hz9 hz9Var, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, wqb wqbVar) {
        super(null, i, view, tL_reactionCount, true, wqbVar);
        this.g0 = hz9Var;
    }

    @Override
    public final boolean e() {
        if (this.v <= 0 && !this.t && this.E.l == 1.0f) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean h() {
        return !e();
    }

    @Override
    public final int i() {
        return 18;
    }

    @Override
    public final void r(float f) {
        int i;
        int i2;
        int v0;
        int i3 = this.h;
        hz9 hz9Var = this.g0;
        boolean z = hz9Var.e;
        iz9 iz9Var = hz9Var.s;
        if (z) {
            i = brb.wk;
        } else {
            i = brb.mb;
        }
        this.M = co2.f(f, i3, brb.v0(i, iz9Var.c));
        int i4 = this.f;
        if (hz9Var.e) {
            i2 = brb.v0(brb.tk, iz9Var.c);
        } else {
            i2 = 0;
        }
        int f2 = co2.f(f, i4, i2);
        this.N = f2;
        this.M = brb.v(f2, this.M);
        int i5 = this.g;
        if (hz9Var.e) {
            v0 = 1526726655;
        } else {
            v0 = brb.v0(brb.nb, iz9Var.c);
        }
        this.O = co2.f(f, i5, v0);
    }
}
