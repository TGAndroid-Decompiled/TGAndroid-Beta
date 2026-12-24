package defpackage;

import android.content.Context;
public final class ewc extends nwc {
    public final owc v0;

    public ewc(owc owcVar, Context context, boolean z, int i, k0c k0cVar) {
        super(i, k0cVar, context, z);
        this.v0 = owcVar;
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
        this.v0.z(i3, z);
    }
}
