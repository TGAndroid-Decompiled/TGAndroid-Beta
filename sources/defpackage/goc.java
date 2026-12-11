package defpackage;

import android.graphics.drawable.Drawable;
public final class goc extends zo2 {
    public final hoc E;

    public goc(hoc hocVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = hocVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        hoc hocVar = this.E;
        boolean z = hocVar.d;
        float f = hocVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
