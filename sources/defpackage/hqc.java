package defpackage;

import android.graphics.drawable.Drawable;
public final class hqc extends lp2 {
    public final iqc E;

    public hqc(iqc iqcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = iqcVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        iqc iqcVar = this.E;
        boolean z = iqcVar.d;
        float f = iqcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
