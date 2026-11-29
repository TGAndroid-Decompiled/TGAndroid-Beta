package defpackage;

import android.content.Context;
public final class l77 extends bd2 {
    public final js Md;

    public l77(js jsVar, Context context, int i, oz6 oz6Var, wqb wqbVar) {
        super(context, i, false, oz6Var, wqbVar);
        this.Md = jsVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((n77) this.Md.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = n77.e0;
        ((n77) this.Md.d).h(this);
    }

    @Override
    public final void z3(s67 s67Var, n67 n67Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(s67Var, n67Var, z, z2, z3, z4);
        int i = n77.e0;
        ((n77) this.Md.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((n77) this.Md.d).f.invalidate();
    }
}
