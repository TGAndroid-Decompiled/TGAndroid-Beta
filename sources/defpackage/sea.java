package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class sea extends nm9 {
    public final tea g0;

    public sea(tea teaVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, h8c h8cVar) {
        super(null, i, view, tL_reactionCount, true, h8cVar);
        this.g0 = teaVar;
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
        tea teaVar = this.g0;
        boolean z = teaVar.e;
        uea ueaVar = teaVar.s;
        if (z) {
            i = l8c.ok;
        } else {
            i = l8c.gb;
        }
        this.M = or2.f(f, i3, l8c.u0(i, ueaVar.c));
        int i4 = this.f;
        if (teaVar.e) {
            i2 = l8c.u0(l8c.lk, ueaVar.c);
        } else {
            i2 = 0;
        }
        int f2 = or2.f(f, i4, i2);
        this.N = f2;
        this.M = l8c.s(f2, this.M);
        int i5 = this.g;
        if (teaVar.e) {
            u0 = 1526726655;
        } else {
            u0 = l8c.u0(l8c.hb, ueaVar.c);
        }
        this.O = or2.f(f, i5, u0);
    }
}
