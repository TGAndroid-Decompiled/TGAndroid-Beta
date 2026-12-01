package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class h1a extends k99 {
    public final i1a g0;

    public h1a(i1a i1aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, ysb ysbVar) {
        super(null, i, view, tL_reactionCount, true, ysbVar);
        this.g0 = i1aVar;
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
        i1a i1aVar = this.g0;
        boolean z = i1aVar.e;
        j1a j1aVar = i1aVar.s;
        if (z) {
            i = ctb.wk;
        } else {
            i = ctb.mb;
        }
        this.M = yn2.f(f, i3, ctb.v0(i, j1aVar.c));
        int i4 = this.f;
        if (i1aVar.e) {
            i2 = ctb.v0(ctb.tk, j1aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = yn2.f(f, i4, i2);
        this.N = f2;
        this.M = ctb.v(f2, this.M);
        int i5 = this.g;
        if (i1aVar.e) {
            v0 = 1526726655;
        } else {
            v0 = ctb.v0(ctb.nb, j1aVar.c);
        }
        this.O = yn2.f(f, i5, v0);
    }
}
