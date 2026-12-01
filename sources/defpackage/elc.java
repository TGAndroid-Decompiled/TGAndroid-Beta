package defpackage;

import android.graphics.drawable.Drawable;
public final class elc extends co2 {
    public final flc E;

    public elc(flc flcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = flcVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        flc flcVar = this.E;
        boolean z = flcVar.d;
        float f = flcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
