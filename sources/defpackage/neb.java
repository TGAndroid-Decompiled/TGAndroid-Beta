package defpackage;

import android.content.Context;
import android.view.View;
public final class neb extends dd8 {
    public final oeb F3;

    public neb(oeb oebVar, Context context, dkb dkbVar, bd8 bd8Var, b83 b83Var) {
        super(context, dkbVar, bd8Var, b83Var);
        this.F3 = oebVar;
    }

    @Override
    public final void invalidate() {
        if (bn5.c) {
            bn5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final boolean w0() {
        if (getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.F3.f.getCurrentItem()) {
            return true;
        }
        return false;
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (bn5.c) {
            bn5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
