package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class j5a extends vd9 {
    public final k5a g0;

    public j5a(k5a k5aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, yxb yxbVar) {
        super(null, i, view, tL_reactionCount, true, yxbVar);
        this.g0 = k5aVar;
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
        k5a k5aVar = this.g0;
        boolean z = k5aVar.e;
        l5a l5aVar = k5aVar.s;
        if (z) {
            i = cyb.ok;
        } else {
            i = cyb.gb;
        }
        this.M = hp2.f(f, i3, cyb.u0(i, l5aVar.c));
        int i4 = this.f;
        if (k5aVar.e) {
            i2 = cyb.u0(cyb.lk, l5aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = hp2.f(f, i4, i2);
        this.N = f2;
        this.M = cyb.s(f2, this.M);
        int i5 = this.g;
        if (k5aVar.e) {
            u0 = 1526726655;
        } else {
            u0 = cyb.u0(cyb.hb, l5aVar.c);
        }
        this.O = hp2.f(f, i5, u0);
    }
}
