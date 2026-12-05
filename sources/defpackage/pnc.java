package defpackage;

import android.graphics.drawable.Drawable;
public final class pnc extends qo2 {
    public final qnc E;

    public pnc(qnc qncVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = qncVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        qnc qncVar = this.E;
        boolean z = qncVar.d;
        float f = qncVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
