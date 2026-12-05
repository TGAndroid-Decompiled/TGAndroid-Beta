package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class e3a extends lb9 {
    public final f3a g0;

    public e3a(f3a f3aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, hvb hvbVar) {
        super(null, i, view, tL_reactionCount, true, hvbVar);
        this.g0 = f3aVar;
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
        f3a f3aVar = this.g0;
        boolean z = f3aVar.e;
        g3a g3aVar = f3aVar.s;
        if (z) {
            i = lvb.wk;
        } else {
            i = lvb.mb;
        }
        this.M = mo2.f(f, i3, lvb.v0(i, g3aVar.c));
        int i4 = this.f;
        if (f3aVar.e) {
            i2 = lvb.v0(lvb.tk, g3aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = mo2.f(f, i4, i2);
        this.N = f2;
        this.M = lvb.v(f2, this.M);
        int i5 = this.g;
        if (f3aVar.e) {
            v0 = 1526726655;
        } else {
            v0 = lvb.v0(lvb.nb, g3aVar.c);
        }
        this.O = mo2.f(f, i5, v0);
    }
}
