package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class i7a extends tf9 {
    public final j7a g0;

    public i7a(j7a j7aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, k0c k0cVar) {
        super(null, i, view, tL_reactionCount, true, k0cVar);
        this.g0 = j7aVar;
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
        j7a j7aVar = this.g0;
        boolean z = j7aVar.e;
        k7a k7aVar = j7aVar.s;
        if (z) {
            i = p0c.ok;
        } else {
            i = p0c.gb;
        }
        this.M = fp2.f(f, i3, p0c.u0(i, k7aVar.c));
        int i4 = this.f;
        if (j7aVar.e) {
            i2 = p0c.u0(p0c.lk, k7aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = fp2.f(f, i4, i2);
        this.N = f2;
        this.M = p0c.s(f2, this.M);
        int i5 = this.g;
        if (j7aVar.e) {
            u0 = 1526726655;
        } else {
            u0 = p0c.u0(p0c.hb, k7aVar.c);
        }
        this.O = fp2.f(f, i5, u0);
    }
}
