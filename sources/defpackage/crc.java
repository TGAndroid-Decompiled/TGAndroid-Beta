package defpackage;

import android.content.Context;
public final class crc extends lrc {
    public final mrc u0;

    public crc(mrc mrcVar, Context context, boolean z, int i, iwb iwbVar) {
        super(i, iwbVar, context, z);
        this.u0 = mrcVar;
    }

    @Override
    public final void f(float f, int i, int i2) {
        int i3;
        boolean z;
        super.f(f, i, i2);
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
        this.u0.z(i3, z);
    }
}
