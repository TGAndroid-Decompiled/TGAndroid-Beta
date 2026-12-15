package defpackage;

import android.content.Context;
public final class vsc extends etc {
    public final ftc v0;

    public vsc(ftc ftcVar, Context context, boolean z, int i, ayb aybVar) {
        super(i, aybVar, context, z);
        this.v0 = ftcVar;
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
