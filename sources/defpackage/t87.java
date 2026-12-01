package defpackage;

import android.content.Context;
public final class t87 extends yc2 {
    public final ir Md;

    public t87(ir irVar, Context context, int i, u07 u07Var, vsb vsbVar) {
        super(context, i, false, u07Var, vsbVar);
        this.Md = irVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((v87) this.Md.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = v87.e0;
        ((v87) this.Md.d).h(this);
    }

    @Override
    public final void z3(z77 z77Var, u77 u77Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(z77Var, u77Var, z, z2, z3, z4);
        int i = v87.e0;
        ((v87) this.Md.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((v87) this.Md.d).f.invalidate();
    }
}
