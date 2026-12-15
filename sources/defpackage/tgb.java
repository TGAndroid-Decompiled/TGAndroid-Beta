package defpackage;

import android.content.Context;
import android.view.View;
public final class tgb extends ff8 {
    public final ugb G3;

    public tgb(ugb ugbVar, Context context, qmb qmbVar, df8 df8Var, s83 s83Var) {
        super(context, qmbVar, df8Var, s83Var);
        this.G3 = ugbVar;
    }

    @Override
    public final void invalidate() {
        if (cp5.c) {
            cp5.b.add(this);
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
        if (cp5.c) {
            cp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
