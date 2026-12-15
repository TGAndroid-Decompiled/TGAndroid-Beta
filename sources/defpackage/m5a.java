package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class m5a extends yd9 {
    public final n5a g0;

    public m5a(n5a n5aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, cyb cybVar) {
        super(null, i, view, tL_reactionCount, true, cybVar);
        this.g0 = n5aVar;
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
        n5a n5aVar = this.g0;
        boolean z = n5aVar.e;
        o5a o5aVar = n5aVar.s;
        if (z) {
            i = gyb.ok;
        } else {
            i = gyb.gb;
        }
        this.M = hp2.f(f, i3, gyb.u0(i, o5aVar.c));
        int i4 = this.f;
        if (n5aVar.e) {
            i2 = gyb.u0(gyb.lk, o5aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = hp2.f(f, i4, i2);
        this.N = f2;
        this.M = gyb.s(f2, this.M);
        int i5 = this.g;
        if (n5aVar.e) {
            u0 = 1526726655;
        } else {
            u0 = gyb.u0(gyb.hb, o5aVar.c);
        }
        this.O = hp2.f(f, i5, u0);
    }
}
