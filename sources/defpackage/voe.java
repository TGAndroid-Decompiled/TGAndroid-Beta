package defpackage;

import android.content.Context;
public final class voe extends epe {
    public final fpe y0;

    public voe(fpe fpeVar, Context context, boolean z, int i, krd krdVar) {
        super(i, krdVar, context, z);
        this.y0 = fpeVar;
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
        this.y0.y(i3, z);
    }
}
