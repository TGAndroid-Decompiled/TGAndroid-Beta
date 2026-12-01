package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class e1a extends i99 {
    public final f1a g0;

    public e1a(f1a f1aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, vsb vsbVar) {
        super(null, i, view, tL_reactionCount, true, vsbVar);
        this.g0 = f1aVar;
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
        int v0;
        int i3 = this.h;
        f1a f1aVar = this.g0;
        boolean z = f1aVar.e;
        g1a g1aVar = f1aVar.s;
        if (z) {
            i = zsb.wk;
        } else {
            i = zsb.mb;
        }
        this.M = yn2.f(f, i3, zsb.v0(i, g1aVar.c));
        int i4 = this.f;
        if (f1aVar.e) {
            i2 = zsb.v0(zsb.tk, g1aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = yn2.f(f, i4, i2);
        this.N = f2;
        this.M = zsb.v(f2, this.M);
        int i5 = this.g;
        if (f1aVar.e) {
            v0 = 1526726655;
        } else {
            v0 = zsb.v0(zsb.nb, g1aVar.c);
        }
        this.O = yn2.f(f, i5, v0);
    }
}
