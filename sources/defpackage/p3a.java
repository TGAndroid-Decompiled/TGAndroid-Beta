package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class p3a extends ub9 {
    public final q3a g0;

    public p3a(q3a q3aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, nvb nvbVar) {
        super(null, i, view, tL_reactionCount, true, nvbVar);
        this.g0 = q3aVar;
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
        q3a q3aVar = this.g0;
        boolean z = q3aVar.e;
        r3a r3aVar = q3aVar.s;
        if (z) {
            i = svb.uk;
        } else {
            i = svb.mb;
        }
        this.M = qo2.f(f, i3, svb.w0(i, r3aVar.c));
        int i4 = this.f;
        if (q3aVar.e) {
            i2 = svb.w0(svb.rk, r3aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = qo2.f(f, i4, i2);
        this.N = f2;
        this.M = svb.v(f2, this.M);
        int i5 = this.g;
        if (q3aVar.e) {
            w0 = 1526726655;
        } else {
            w0 = svb.w0(svb.nb, r3aVar.c);
        }
        this.O = qo2.f(f, i5, w0);
    }
}
