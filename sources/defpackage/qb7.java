package defpackage;

import android.content.Context;
public final class qb7 extends yd2 {
    public final js je;

    public qb7(js jsVar, Context context, int i, s37 s37Var, rxb rxbVar) {
        super(context, i, false, s37Var, rxbVar);
        this.je = jsVar;
    }

    @Override
    public final void A3(xa7 xa7Var, sa7 sa7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.A3(xa7Var, sa7Var, z, z2, z3, z4);
        int i = sb7.e0;
        ((sb7) this.je.d).h(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((sb7) this.je.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = sb7.e0;
        ((sb7) this.je.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((sb7) this.je.d).f.invalidate();
    }
}
