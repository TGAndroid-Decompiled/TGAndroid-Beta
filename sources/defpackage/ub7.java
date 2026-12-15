package defpackage;

import android.content.Context;
public final class ub7 extends yd2 {
    public final js je;

    public ub7(js jsVar, Context context, int i, v37 v37Var, yxb yxbVar) {
        super(context, i, false, v37Var, yxbVar);
        this.je = jsVar;
    }

    @Override
    public final void B3(ab7 ab7Var, va7 va7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.B3(ab7Var, va7Var, z, z2, z3, z4);
        int i = wb7.e0;
        ((wb7) this.je.d).h(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((wb7) this.je.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = wb7.e0;
        ((wb7) this.je.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((wb7) this.je.d).f.invalidate();
    }
}
