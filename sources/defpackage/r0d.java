package defpackage;

import android.graphics.drawable.Drawable;
public final class r0d extends pq2 {
    public final s0d H;

    public r0d(s0d s0dVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = s0dVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        s0d s0dVar = this.H;
        boolean z = s0dVar.d;
        float f = s0dVar.Q;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
