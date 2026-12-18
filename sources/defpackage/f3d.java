package defpackage;

import android.content.Context;
public final class f3d extends o3d {
    public final p3d y0;

    public f3d(p3d p3dVar, Context context, boolean z, int i, f6c f6cVar) {
        super(i, f6cVar, context, z);
        this.y0 = p3dVar;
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
