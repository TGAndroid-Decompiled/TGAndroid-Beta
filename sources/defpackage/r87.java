package defpackage;

import android.content.Context;
public final class r87 extends hc2 {
    public final xs Ye;

    public r87(xs xsVar, Context context, int i, f17 f17Var, wue wueVar) {
        super(context, i, false, f17Var, wueVar);
        this.Ye = xsVar;
    }

    @Override
    public final void P3(z77 z77Var, u77 u77Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.P3(z77Var, u77Var, z, z2, z3, z4);
        int i = s87.h0;
        ((s87) this.Ye.d).h(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((s87) this.Ye.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = s87.h0;
        ((s87) this.Ye.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((s87) this.Ye.d).f.invalidate();
    }
}
