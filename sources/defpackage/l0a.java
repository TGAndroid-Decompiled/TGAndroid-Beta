package defpackage;

import android.view.View;
public final class l0a extends n99 {
    public final m0a g0;

    public l0a(m0a m0aVar, int i, View view, sqc sqcVar, wue wueVar) {
        super(null, i, view, sqcVar, true, wueVar);
        this.g0 = m0aVar;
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
        m0a m0aVar = this.g0;
        boolean z = m0aVar.e;
        n0a n0aVar = m0aVar.s;
        if (z) {
            i = ave.ok;
        } else {
            i = ave.gb;
        }
        this.M = en2.f(f, i3, ave.u0(i, n0aVar.c));
        int i4 = this.f;
        if (m0aVar.e) {
            i2 = ave.u0(ave.lk, n0aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = en2.f(f, i4, i2);
        this.N = f2;
        this.M = ave.s(f2, this.M);
        int i5 = this.g;
        if (m0aVar.e) {
            u0 = 1526726655;
        } else {
            u0 = ave.u0(ave.hb, n0aVar.c);
        }
        this.O = en2.f(f, i5, u0);
    }
}
