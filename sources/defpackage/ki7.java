package defpackage;

import android.content.Context;
public final class ki7 extends dg2 {
    public final lt Ke;

    public ki7(lt ltVar, Context context, int i, ma7 ma7Var, z6c z6cVar) {
        super(context, i, false, ma7Var, z6cVar);
        this.Ke = ltVar;
    }

    @Override
    public final void M3(qh7 qh7Var, lh7 lh7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.M3(qh7Var, lh7Var, z, z2, z3, z4);
        int i = mi7.h0;
        ((mi7) this.Ke.d).h(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((mi7) this.Ke.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = mi7.h0;
        ((mi7) this.Ke.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((mi7) this.Ke.d).f.invalidate();
    }
}
