package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class p4a extends gd9 {
    public final q4a g0;

    public p4a(q4a q4aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, wie wieVar) {
        super(null, i, view, tL_reactionCount, true, wieVar);
        this.g0 = q4aVar;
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
        q4a q4aVar = this.g0;
        boolean z = q4aVar.e;
        r4a r4aVar = q4aVar.s;
        if (z) {
            i = aje.ok;
        } else {
            i = aje.gb;
        }
        this.M = ro2.f(f, i3, aje.u0(i, r4aVar.c));
        int i4 = this.f;
        if (q4aVar.e) {
            i2 = aje.u0(aje.lk, r4aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = ro2.f(f, i4, i2);
        this.N = f2;
        this.M = aje.s(f2, this.M);
        int i5 = this.g;
        if (q4aVar.e) {
            u0 = 1526726655;
        } else {
            u0 = aje.u0(aje.hb, r4aVar.c);
        }
        this.O = ro2.f(f, i5, u0);
    }
}
