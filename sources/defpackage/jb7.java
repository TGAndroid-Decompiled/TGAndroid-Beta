package defpackage;

import android.content.Context;
public final class jb7 extends vd2 {
    public final is Nd;

    public jb7(is isVar, Context context, int i, j37 j37Var, iwb iwbVar) {
        super(context, i, false, j37Var, iwbVar);
        this.Nd = isVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((lb7) this.Nd.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = lb7.e0;
        ((lb7) this.Nd.d).h(this);
    }

    @Override
    public final void w3(pa7 pa7Var, ka7 ka7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.w3(pa7Var, ka7Var, z, z2, z3, z4);
        int i = lb7.e0;
        ((lb7) this.Nd.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((lb7) this.Nd.d).f.invalidate();
    }
}
