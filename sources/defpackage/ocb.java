package defpackage;

import android.content.Context;
import android.view.View;
public final class ocb extends nb8 {
    public final pcb Z3;

    public ocb(pcb pcbVar, Context context, gib gibVar, lb8 lb8Var, w73 w73Var) {
        super(context, gibVar, lb8Var, w73Var);
        this.Z3 = pcbVar;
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
        if (mm5.c) {
            mm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (mm5.c) {
            mm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
