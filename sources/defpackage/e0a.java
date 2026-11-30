package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class e0a extends i89 {
    public final f0a g0;

    public e0a(f0a f0aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, trb trbVar) {
        super(null, i, view, tL_reactionCount, true, trbVar);
        this.g0 = f0aVar;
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
        f0a f0aVar = this.g0;
        boolean z = f0aVar.e;
        g0a g0aVar = f0aVar.s;
        if (z) {
            i = xrb.wk;
        } else {
            i = xrb.mb;
        }
        this.M = fn2.f(f, i3, xrb.v0(i, g0aVar.c));
        int i4 = this.f;
        if (f0aVar.e) {
            i2 = xrb.v0(xrb.tk, g0aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = fn2.f(f, i4, i2);
        this.N = f2;
        this.M = xrb.v(f2, this.M);
        int i5 = this.g;
        if (f0aVar.e) {
            v0 = 1526726655;
        } else {
            v0 = xrb.v0(xrb.nb, g0aVar.c);
        }
        this.O = fn2.f(f, i5, v0);
    }
}
