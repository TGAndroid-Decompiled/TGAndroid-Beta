package defpackage;

import android.content.Context;
import android.view.View;
public final class mpb extends jm8 {
    public final npb J3;

    public mpb(npb npbVar, Context context, nvb nvbVar, hm8 hm8Var, ab3 ab3Var) {
        super(context, nvbVar, hm8Var, ab3Var);
        this.J3 = npbVar;
    }

    @Override
    public final void invalidate() {
        if (zu5.c) {
            zu5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final boolean w0() {
        if (getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.J3.f.getCurrentItem()) {
            return true;
        }
        return false;
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (zu5.c) {
            zu5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
