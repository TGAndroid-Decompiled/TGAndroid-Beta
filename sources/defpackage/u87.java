package defpackage;

import android.content.Context;
public final class u87 extends yc2 {
    public final ir Md;

    public u87(ir irVar, Context context, int i, v07 v07Var, ysb ysbVar) {
        super(context, i, false, v07Var, ysbVar);
        this.Md = irVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((w87) this.Md.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = w87.e0;
        ((w87) this.Md.d).h(this);
    }

    @Override
    public final void z3(a87 a87Var, v77 v77Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(a87Var, v77Var, z, z2, z3, z4);
        int i = w87.e0;
        ((w87) this.Md.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((w87) this.Md.d).f.invalidate();
    }
}
