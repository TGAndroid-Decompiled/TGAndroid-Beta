package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class sda extends nl9 {
    public final tda g0;

    public sda(tda tdaVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, z6c z6cVar) {
        super(null, i, view, tL_reactionCount, true, z6cVar);
        this.g0 = tdaVar;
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
        tda tdaVar = this.g0;
        boolean z = tdaVar.e;
        uda udaVar = tdaVar.s;
        if (z) {
            i = d7c.ok;
        } else {
            i = d7c.gb;
        }
        this.M = mr2.f(f, i3, d7c.u0(i, udaVar.c));
        int i4 = this.f;
        if (tdaVar.e) {
            i2 = d7c.u0(d7c.lk, udaVar.c);
        } else {
            i2 = 0;
        }
        int f2 = mr2.f(f, i4, i2);
        this.N = f2;
        this.M = d7c.s(f2, this.M);
        int i5 = this.g;
        if (tdaVar.e) {
            u0 = 1526726655;
        } else {
            u0 = d7c.u0(d7c.hb, udaVar.c);
        }
        this.O = mr2.f(f, i5, u0);
    }
}
