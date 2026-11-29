package defpackage;

import android.content.Context;
import android.view.View;
public final class r9b extends x88 {
    public final s9b V3;

    public r9b(s9b s9bVar, Context context, lfb lfbVar, v88 v88Var, f73 f73Var) {
        super(context, lfbVar, v88Var, f73Var);
        this.V3 = s9bVar;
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
        if (mk5.c) {
            mk5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (mk5.c) {
            mk5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
