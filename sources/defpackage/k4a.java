package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class k4a extends zc9 {
    public final l4a g0;

    public k4a(l4a l4aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, iwb iwbVar) {
        super(null, i, view, tL_reactionCount, true, iwbVar);
        this.g0 = l4aVar;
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
        int w0;
        int i3 = this.h;
        l4a l4aVar = this.g0;
        boolean z = l4aVar.e;
        m4a m4aVar = l4aVar.s;
        if (z) {
            i = nwb.uk;
        } else {
            i = nwb.mb;
        }
        this.M = vo2.f(f, i3, nwb.w0(i, m4aVar.c));
        int i4 = this.f;
        if (l4aVar.e) {
            i2 = nwb.w0(nwb.rk, m4aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = vo2.f(f, i4, i2);
        this.N = f2;
        this.M = nwb.v(f2, this.M);
        int i5 = this.g;
        if (l4aVar.e) {
            w0 = 1526726655;
        } else {
            w0 = nwb.w0(nwb.nb, m4aVar.c);
        }
        this.O = vo2.f(f, i5, w0);
    }
}
