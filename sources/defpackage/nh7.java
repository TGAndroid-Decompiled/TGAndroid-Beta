package defpackage;

import android.content.Context;
public final class nh7 extends bf2 {
    public final ks qe;

    public nh7(ks ksVar, Context context, int i, p97 p97Var, f6c f6cVar) {
        super(context, i, false, p97Var, f6cVar);
        this.qe = ksVar;
    }

    @Override
    public final void D3(ug7 ug7Var, pg7 pg7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.D3(ug7Var, pg7Var, z, z2, z3, z4);
        int i = ph7.h0;
        ((ph7) this.qe.d).h(this);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((ph7) this.qe.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = ph7.h0;
        ((ph7) this.qe.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((ph7) this.qe.d).f.invalidate();
    }
}
