package defpackage;

import android.content.Context;
public final class tsc extends ctc {
    public final dtc v0;

    public tsc(dtc dtcVar, Context context, boolean z, int i, yxb yxbVar) {
        super(i, yxbVar, context, z);
        this.v0 = dtcVar;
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
