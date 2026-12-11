package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class b4a extends qc9 {
    public final c4a g0;

    public b4a(c4a c4aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, ewb ewbVar) {
        super(null, i, view, tL_reactionCount, true, ewbVar);
        this.g0 = c4aVar;
    }

    @Override
    public final boolean e() {
        if (this.v <= 0 && !this.t && this.E.l == 1.0f) {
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
    public final void r(float f) {
        int i;
        int i2;
        int w0;
        int i3 = this.h;
        c4a c4aVar = this.g0;
        boolean z = c4aVar.e;
        d4a d4aVar = c4aVar.s;
        if (z) {
            i = jwb.uk;
        } else {
            i = jwb.mb;
        }
        this.M = vo2.f(f, i3, jwb.w0(i, d4aVar.c));
        int i4 = this.f;
        if (c4aVar.e) {
            i2 = jwb.w0(jwb.rk, d4aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = vo2.f(f, i4, i2);
        this.N = f2;
        this.M = jwb.v(f2, this.M);
        int i5 = this.g;
        if (c4aVar.e) {
            w0 = 1526726655;
        } else {
            w0 = jwb.w0(jwb.nb, d4aVar.c);
        }
        this.O = vo2.f(f, i5, w0);
    }
}
