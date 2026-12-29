package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class k6a extends ye9 {
    public final l6a g0;

    public k6a(l6a l6aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, ule uleVar) {
        super(null, i, view, tL_reactionCount, true, uleVar);
        this.g0 = l6aVar;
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
        l6a l6aVar = this.g0;
        boolean z = l6aVar.e;
        m6a m6aVar = l6aVar.s;
        if (z) {
            i = yle.ok;
        } else {
            i = yle.gb;
        }
        this.M = so2.f(f, i3, yle.u0(i, m6aVar.c));
        int i4 = this.f;
        if (l6aVar.e) {
            i2 = yle.u0(yle.lk, m6aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = so2.f(f, i4, i2);
        this.N = f2;
        this.M = yle.s(f2, this.M);
        int i5 = this.g;
        if (l6aVar.e) {
            u0 = 1526726655;
        } else {
            u0 = yle.u0(yle.hb, m6aVar.c);
        }
        this.O = so2.f(f, i5, u0);
    }
}
