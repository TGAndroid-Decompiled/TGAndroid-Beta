package defpackage;

import android.graphics.drawable.Drawable;
public final class jqc extends lp2 {
    public final kqc E;

    public jqc(kqc kqcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = kqcVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        kqc kqcVar = this.E;
        boolean z = kqcVar.d;
        float f = kqcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
