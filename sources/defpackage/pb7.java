package defpackage;

import android.content.Context;
public final class pb7 extends od2 {
    public final vs Ke;

    public pb7(vs vsVar, Context context, int i, w37 w37Var, wie wieVar) {
        super(context, i, false, w37Var, wieVar);
        this.Ke = vsVar;
    }

    @Override
    public final void N3(xa7 xa7Var, ra7 ra7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.N3(xa7Var, ra7Var, z, z2, z3, z4);
        int i = qb7.h0;
        ((qb7) this.Ke.d).h(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((qb7) this.Ke.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = qb7.h0;
        ((qb7) this.Ke.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((qb7) this.Ke.d).f.invalidate();
    }
}
