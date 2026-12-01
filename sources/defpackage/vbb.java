package defpackage;

import android.content.Context;
import android.view.View;
public final class vbb extends xa8 {
    public final wbb V3;

    public vbb(wbb wbbVar, Context context, nhb nhbVar, va8 va8Var, d73 d73Var) {
        super(context, nhbVar, va8Var, d73Var);
        this.V3 = wbbVar;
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
        if (tl5.c) {
            tl5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (tl5.c) {
            tl5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
