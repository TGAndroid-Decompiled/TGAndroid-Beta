package defpackage;

import android.graphics.drawable.Drawable;
public final class rof extends in2 {
    public final sof H;

    public rof(sof sofVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = sofVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        sof sofVar = this.H;
        boolean z = sofVar.n;
        float f = sofVar.U;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
