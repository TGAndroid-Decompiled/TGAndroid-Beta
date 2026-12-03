package defpackage;

import android.content.Context;
public final class m97 extends ld2 {
    public final vr Pd;

    public m97(vr vrVar, Context context, int i, n17 n17Var, rtb rtbVar) {
        super(context, i, false, n17Var, rtbVar);
        this.Pd = vrVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((o97) this.Pd.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = o97.e0;
        ((o97) this.Pd.d).h(this);
    }

    @Override
    public final void z3(s87 s87Var, n87 n87Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(s87Var, n87Var, z, z2, z3, z4);
        int i = o97.e0;
        ((o97) this.Pd.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((o97) this.Pd.d).f.invalidate();
    }
}
