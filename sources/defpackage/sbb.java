package defpackage;

import android.content.Context;
import android.view.View;
public final class sbb extends ua8 {
    public final tbb V3;

    public sbb(tbb tbbVar, Context context, khb khbVar, sa8 sa8Var, d73 d73Var) {
        super(context, khbVar, sa8Var, d73Var);
        this.V3 = tbbVar;
    }

    @Override
    public final boolean C0() {
        if (getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.V3.f.getCurrentItem()) {
            return true;
        }
        return false;
    }

    @Override
    public final void invalidate() {
        if (sl5.c) {
            sl5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (sl5.c) {
            sl5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
