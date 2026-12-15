package defpackage;

import android.graphics.drawable.Drawable;
public final class lqc extends lp2 {
    public final mqc E;

    public lqc(mqc mqcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = mqcVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        mqc mqcVar = this.E;
        boolean z = mqcVar.d;
        float f = mqcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
