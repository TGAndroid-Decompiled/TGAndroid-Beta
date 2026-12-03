package defpackage;

import android.content.Context;
public final class o97 extends md2 {
    public final wr Pd;

    public o97(wr wrVar, Context context, int i, p17 p17Var, stb stbVar) {
        super(context, i, false, p17Var, stbVar);
        this.Pd = wrVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((q97) this.Pd.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = q97.e0;
        ((q97) this.Pd.d).h(this);
    }

    @Override
    public final void z3(u87 u87Var, p87 p87Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(u87Var, p87Var, z, z2, z3, z4);
        int i = q97.e0;
        ((q97) this.Pd.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((q97) this.Pd.d).f.invalidate();
    }
}
