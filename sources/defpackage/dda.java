package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class dda extends tk9 {
    public final eda g0;

    public dda(eda edaVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, f6c f6cVar) {
        super(null, i, view, tL_reactionCount, true, f6cVar);
        this.g0 = edaVar;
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
        eda edaVar = this.g0;
        boolean z = edaVar.e;
        fda fdaVar = edaVar.s;
        if (z) {
            i = j6c.ok;
        } else {
            i = j6c.gb;
        }
        this.M = lq2.f(f, i3, j6c.u0(i, fdaVar.c));
        int i4 = this.f;
        if (edaVar.e) {
            i2 = j6c.u0(j6c.lk, fdaVar.c);
        } else {
            i2 = 0;
        }
        int f2 = lq2.f(f, i4, i2);
        this.N = f2;
        this.M = j6c.s(f2, this.M);
        int i5 = this.g;
        if (edaVar.e) {
            u0 = 1526726655;
        } else {
            u0 = j6c.u0(j6c.hb, fdaVar.c);
        }
        this.O = lq2.f(f, i5, u0);
    }
}
