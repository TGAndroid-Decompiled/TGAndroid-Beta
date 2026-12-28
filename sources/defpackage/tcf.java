package defpackage;

import android.graphics.drawable.Drawable;
public final class tcf extends vo2 {
    public final ucf H;

    public tcf(ucf ucfVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = ucfVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        ucf ucfVar = this.H;
        boolean z = ucfVar.n;
        float f = ucfVar.U;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
