package defpackage;

import android.content.Context;
public final class vc7 extends pd2 {
    public final vs Ye;

    public vc7(vs vsVar, Context context, int i, d57 d57Var, ule uleVar) {
        super(context, i, false, d57Var, uleVar);
        this.Ye = vsVar;
    }

    @Override
    public final void P3(dc7 dc7Var, xb7 xb7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.P3(dc7Var, xb7Var, z, z2, z3, z4);
        int i = wc7.h0;
        ((wc7) this.Ye.d).h(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((wc7) this.Ye.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = wc7.h0;
        ((wc7) this.Ye.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((wc7) this.Ye.d).f.invalidate();
    }
}
