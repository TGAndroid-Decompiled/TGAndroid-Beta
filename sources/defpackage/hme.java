package defpackage;

import android.graphics.drawable.Drawable;
public final class hme extends kr2 {
    public final ime H;

    public hme(ime imeVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = imeVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        ime imeVar = this.H;
        boolean z = imeVar.n;
        float f = imeVar.U;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
