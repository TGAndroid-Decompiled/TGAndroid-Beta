package defpackage;

import android.content.Context;
import android.view.View;
public final class eeb extends wc8 {
    public final feb Z3;

    public eeb(feb febVar, Context context, ujb ujbVar, uc8 uc8Var, w73 w73Var) {
        super(context, ujbVar, uc8Var, w73Var);
        this.Z3 = febVar;
    }

    @Override
    public final boolean E0() {
        if (getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.Z3.f.getCurrentItem()) {
            return true;
        }
        return false;
    }

    @Override
    public final void invalidate() {
        if (vm5.c) {
            vm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (vm5.c) {
            vm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
