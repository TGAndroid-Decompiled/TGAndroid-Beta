package defpackage;

import android.graphics.drawable.Drawable;
public final class blc extends co2 {
    public final clc E;

    public blc(clc clcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = clcVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        clc clcVar = this.E;
        boolean z = clcVar.d;
        float f = clcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
