package defpackage;

import android.content.Context;
public final class vb7 extends yd2 {
    public final js je;

    public vb7(js jsVar, Context context, int i, w37 w37Var, ayb aybVar) {
        super(context, i, false, w37Var, aybVar);
        this.je = jsVar;
    }

    @Override
    public final void B3(bb7 bb7Var, wa7 wa7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.B3(bb7Var, wa7Var, z, z2, z3, z4);
        int i = xb7.e0;
        ((xb7) this.je.d).h(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((xb7) this.je.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = xb7.e0;
        ((xb7) this.je.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((xb7) this.je.d).f.invalidate();
    }
}
