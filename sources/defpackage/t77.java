package defpackage;

import android.content.Context;
public final class t77 extends fc2 {
    public final jr Md;

    public t77(jr jrVar, Context context, int i, wz6 wz6Var, trb trbVar) {
        super(context, i, false, wz6Var, trbVar);
        this.Md = jrVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((v77) this.Md.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = v77.e0;
        ((v77) this.Md.d).h(this);
    }

    @Override
    public final void z3(a77 a77Var, v67 v67Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(a77Var, v67Var, z, z2, z3, z4);
        int i = v77.e0;
        ((v77) this.Md.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((v77) this.Md.d).f.invalidate();
    }
}
