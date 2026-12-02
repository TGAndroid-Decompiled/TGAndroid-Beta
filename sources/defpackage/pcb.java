package defpackage;

import android.content.Context;
import android.view.View;
public final class pcb extends ob8 {
    public final qcb Z3;

    public pcb(qcb qcbVar, Context context, hib hibVar, mb8 mb8Var, w73 w73Var) {
        super(context, hibVar, mb8Var, w73Var);
        this.Z3 = qcbVar;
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
        if (nm5.c) {
            nm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (nm5.c) {
            nm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
