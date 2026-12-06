package defpackage;

import android.content.Context;
public final class ea7 extends qd2 {
    public final bs Nd;

    public ea7(bs bsVar, Context context, int i, f27 f27Var, nvb nvbVar) {
        super(context, i, false, f27Var, nvbVar);
        this.Nd = bsVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((ga7) this.Nd.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = ga7.e0;
        ((ga7) this.Nd.d).h(this);
    }

    @Override
    public final void w3(k97 k97Var, f97 f97Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.w3(k97Var, f97Var, z, z2, z3, z4);
        int i = ga7.e0;
        ((ga7) this.Nd.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((ga7) this.Nd.d).f.invalidate();
    }
}
