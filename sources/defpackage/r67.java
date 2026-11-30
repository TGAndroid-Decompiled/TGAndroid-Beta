package defpackage;

import android.content.Context;
public final class r67 extends ec2 {
    public final jr Md;

    public r67(jr jrVar, Context context, int i, vy6 vy6Var, kqb kqbVar) {
        super(context, i, false, vy6Var, kqbVar);
        this.Md = jrVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        ((t67) this.Md.d).f.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = t67.e0;
        ((t67) this.Md.d).h(this);
    }

    @Override
    public final void z3(y57 y57Var, t57 t57Var, boolean z, boolean z2, boolean z3, boolean z4) {
        super.z3(y57Var, t57Var, z, z2, z3, z4);
        int i = t67.e0;
        ((t67) this.Md.d).h(this);
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ((t67) this.Md.d).f.invalidate();
    }
}
