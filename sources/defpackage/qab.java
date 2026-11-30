package defpackage;

import android.content.Context;
import android.view.View;
public final class qab extends t98 {
    public final rab V3;

    public qab(rab rabVar, Context context, jgb jgbVar, r98 r98Var, j63 j63Var) {
        super(context, jgbVar, r98Var, j63Var);
        this.V3 = rabVar;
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
        if (vk5.c) {
            vk5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (vk5.c) {
            vk5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
