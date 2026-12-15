package defpackage;

import android.content.Context;
public final class lsc extends usc {
    public final vsc v0;

    public lsc(vsc vscVar, Context context, boolean z, int i, rxb rxbVar) {
        super(i, rxbVar, context, z);
        this.v0 = vscVar;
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
