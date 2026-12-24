package defpackage;

import android.graphics.drawable.Drawable;
public final class b3d extends sr2 {
    public final c3d H;

    public b3d(c3d c3dVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = c3dVar;
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        c3d c3dVar = this.H;
        boolean z = c3dVar.n;
        float f = c3dVar.U;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
