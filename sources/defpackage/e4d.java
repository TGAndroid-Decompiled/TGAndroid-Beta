package defpackage;

import android.content.Context;
public final class e4d extends n4d {
    public final o4d y0;

    public e4d(o4d o4dVar, Context context, boolean z, int i, z6c z6cVar) {
        super(i, z6cVar, context, z);
        this.y0 = o4dVar;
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
