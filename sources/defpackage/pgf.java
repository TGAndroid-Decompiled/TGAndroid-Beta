package defpackage;

import android.graphics.drawable.Drawable;
public final class pgf extends wo2 {
    public final qgf H;

    public pgf(qgf qgfVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = qgfVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        qgf qgfVar = this.H;
        boolean z = qgfVar.n;
        float f = qgfVar.U;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
