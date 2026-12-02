package defpackage;

import android.content.Context;
public final class n97 extends ld2 {
    public final vr Pd;

    public n97(vr vrVar, Context context, int i, o17 o17Var, stb stbVar) {
        super(context, i, false, o17Var, stbVar);
        this.Pd = vrVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((p97) this.Pd.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = p97.e0;
        ((p97) this.Pd.d).h(this);
    }

    @Override
    public final void z3(t87 t87Var, o87 o87Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(t87Var, o87Var, z, z2, z3, z4);
        int i = p97.e0;
        ((p97) this.Pd.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((p97) this.Pd.d).f.invalidate();
    }
}
