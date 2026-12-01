package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class i1a extends m99 {
    public final j1a g0;

    public i1a(j1a j1aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, atb atbVar) {
        super(null, i, view, tL_reactionCount, true, atbVar);
        this.g0 = j1aVar;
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
        j1a j1aVar = this.g0;
        boolean z = j1aVar.e;
        k1a k1aVar = j1aVar.s;
        if (z) {
            i = etb.wk;
        } else {
            i = etb.mb;
        }
        this.M = yn2.f(f, i3, etb.v0(i, k1aVar.c));
        int i4 = this.f;
        if (j1aVar.e) {
            i2 = etb.v0(etb.tk, k1aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = yn2.f(f, i4, i2);
        this.N = f2;
        this.M = etb.v(f2, this.M);
        int i5 = this.g;
        if (j1aVar.e) {
            v0 = 1526726655;
        } else {
            v0 = etb.v0(etb.nb, k1aVar.c);
        }
        this.O = yn2.f(f, i5, v0);
    }
}
