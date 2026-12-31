package defpackage;

import android.content.Context;
public final class krf extends trf {
    public final urf y0;

    public krf(urf urfVar, Context context, boolean z, int i, wue wueVar) {
        super(i, wueVar, context, z);
        this.y0 = urfVar;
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
        this.y0.x(i3, z);
    }
}
