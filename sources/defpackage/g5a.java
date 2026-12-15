package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class g5a extends sd9 {
    public final h5a g0;

    public g5a(h5a h5aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, rxb rxbVar) {
        super(null, i, view, tL_reactionCount, true, rxbVar);
        this.g0 = h5aVar;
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
        h5a h5aVar = this.g0;
        boolean z = h5aVar.e;
        i5a i5aVar = h5aVar.s;
        if (z) {
            i = vxb.ok;
        } else {
            i = vxb.gb;
        }
        this.M = hp2.f(f, i3, vxb.u0(i, i5aVar.c));
        int i4 = this.f;
        if (h5aVar.e) {
            i2 = vxb.u0(vxb.lk, i5aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = hp2.f(f, i4, i2);
        this.N = f2;
        this.M = vxb.s(f2, this.M);
        int i5 = this.g;
        if (h5aVar.e) {
            u0 = 1526726655;
        } else {
            u0 = vxb.u0(vxb.hb, i5aVar.c);
        }
        this.O = hp2.f(f, i5, u0);
    }
}
