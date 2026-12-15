package defpackage;

import android.content.Context;
import android.view.View;
public final class vgb extends hf8 {
    public final wgb G3;

    public vgb(wgb wgbVar, Context context, smb smbVar, ff8 ff8Var, s83 s83Var) {
        super(context, smbVar, ff8Var, s83Var);
        this.G3 = wgbVar;
    }

    @Override
    public final void invalidate() {
        if (ep5.c) {
            ep5.b.add(this);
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
        if (ep5.c) {
            ep5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
