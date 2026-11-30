package defpackage;

import android.graphics.drawable.Drawable;
public final class oic extends in2 {
    public final pic E;

    public oic(pic picVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = picVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        pic picVar = this.E;
        boolean z = picVar.d;
        float f = picVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
