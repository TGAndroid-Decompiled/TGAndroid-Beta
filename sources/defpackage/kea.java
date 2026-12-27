package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class kea extends hm9 {
    public final lea g0;

    public kea(lea leaVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, krd krdVar) {
        super(null, i, view, tL_reactionCount, true, krdVar);
        this.g0 = leaVar;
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
        lea leaVar = this.g0;
        boolean z = leaVar.e;
        mea meaVar = leaVar.s;
        if (z) {
            i = ord.ok;
        } else {
            i = ord.gb;
        }
        this.M = gr2.f(f, i3, ord.u0(i, meaVar.c));
        int i4 = this.f;
        if (leaVar.e) {
            i2 = ord.u0(ord.lk, meaVar.c);
        } else {
            i2 = 0;
        }
        int f2 = gr2.f(f, i4, i2);
        this.N = f2;
        this.M = ord.s(f2, this.M);
        int i5 = this.g;
        if (leaVar.e) {
            u0 = 1526726655;
        } else {
            u0 = ord.u0(ord.hb, meaVar.c);
        }
        this.O = gr2.f(f, i5, u0);
    }
}
