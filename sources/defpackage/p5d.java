package defpackage;

import android.content.Context;
public final class p5d extends y5d {
    public final z5d y0;

    public p5d(z5d z5dVar, Context context, boolean z, int i, h8c h8cVar) {
        super(i, h8cVar, context, z);
        this.y0 = z5dVar;
    }

    @Override
    public final void g(float f, int i, int i2) {
        int i3;
        boolean z;
        super.g(f, i, i2);
        if (f <= 0.5f) {
            i3 = i;
        } else {
            i3 = i2;
        }
        if (i < i2) {
            z = true;
        } else {
            z = false;
        }
        this.y0.z(i3, z);
    }
}
