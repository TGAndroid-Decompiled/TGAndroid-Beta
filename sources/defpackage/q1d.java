package defpackage;

import android.graphics.drawable.Drawable;
public final class q1d extends qr2 {
    public final r1d H;

    public q1d(r1d r1dVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = r1dVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        r1d r1dVar = this.H;
        boolean z = r1dVar.n;
        float f = r1dVar.U;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
