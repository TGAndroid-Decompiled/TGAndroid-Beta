package defpackage;

import android.content.Context;
import android.view.View;
public final class sgb extends ef8 {
    public final tgb G3;

    public sgb(tgb tgbVar, Context context, nmb nmbVar, cf8 cf8Var, s83 s83Var) {
        super(context, nmbVar, cf8Var, s83Var);
        this.G3 = tgbVar;
    }

    @Override
    public final void invalidate() {
        if (bp5.c) {
            bp5.b.add(this);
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
        if (bp5.c) {
            bp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
