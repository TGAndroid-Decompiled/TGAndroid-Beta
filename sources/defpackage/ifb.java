package defpackage;

import android.content.Context;
import android.view.View;
public final class ifb extends ie8 {
    public final jfb F3;

    public ifb(jfb jfbVar, Context context, zkb zkbVar, ge8 ge8Var, g83 g83Var) {
        super(context, zkbVar, ge8Var, g83Var);
        this.F3 = jfbVar;
    }

    @Override
    public final void invalidate() {
        if (fo5.c) {
            fo5.b.add(this);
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
        if (fo5.c) {
            fo5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
