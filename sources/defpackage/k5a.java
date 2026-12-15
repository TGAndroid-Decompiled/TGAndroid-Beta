package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class k5a extends wd9 {
    public final l5a g0;

    public k5a(l5a l5aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, ayb aybVar) {
        super(null, i, view, tL_reactionCount, true, aybVar);
        this.g0 = l5aVar;
    }

    @Override
    public final boolean e() {
        if (this.v <= 0 && !this.t && this.E.k == 1.0f) {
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
    public final void s(float f) {
        int i;
        int i2;
        int u0;
        int i3 = this.h;
        l5a l5aVar = this.g0;
        boolean z = l5aVar.e;
        m5a m5aVar = l5aVar.s;
        if (z) {
            i = eyb.ok;
        } else {
            i = eyb.gb;
        }
        this.M = hp2.f(f, i3, eyb.u0(i, m5aVar.c));
        int i4 = this.f;
        if (l5aVar.e) {
            i2 = eyb.u0(eyb.lk, m5aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = hp2.f(f, i4, i2);
        this.N = f2;
        this.M = eyb.s(f2, this.M);
        int i5 = this.g;
        if (l5aVar.e) {
            u0 = 1526726655;
        } else {
            u0 = eyb.u0(eyb.hb, m5aVar.c);
        }
        this.O = hp2.f(f, i5, u0);
    }
}
