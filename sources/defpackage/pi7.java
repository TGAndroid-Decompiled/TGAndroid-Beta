package defpackage;

import android.content.Context;
public final class pi7 extends wf2 {
    public final jt Ke;

    public pi7(jt jtVar, Context context, int i, ta7 ta7Var, krd krdVar) {
        super(context, i, false, ta7Var, krdVar);
        this.Ke = jtVar;
    }

    @Override
    public final void N3(vh7 vh7Var, qh7 qh7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.N3(vh7Var, qh7Var, z, z2, z3, z4);
        int i = ri7.h0;
        ((ri7) this.Ke.d).h(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((ri7) this.Ke.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = ri7.h0;
        ((ri7) this.Ke.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((ri7) this.Ke.d).f.invalidate();
    }
}
