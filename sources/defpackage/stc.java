package defpackage;

import android.graphics.drawable.Drawable;
public final class stc extends jp2 {
    public final ttc E;

    public stc(ttc ttcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = ttcVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        ttc ttcVar = this.E;
        boolean z = ttcVar.n;
        float f = ttcVar.R;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
