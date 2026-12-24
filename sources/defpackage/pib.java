package defpackage;

import android.content.Context;
import android.view.View;
public final class pib extends vg8 {
    public final qib G3;

    public pib(qib qibVar, Context context, qob qobVar, tg8 tg8Var, n83 n83Var) {
        super(context, qobVar, tg8Var, n83Var);
        this.G3 = qibVar;
    }

    @Override
    public final void invalidate() {
        if (pp5.c) {
            pp5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final boolean w0() {
        if (getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.G3.f.getCurrentItem()) {
            return true;
        }
        return false;
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (pp5.c) {
            pp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
