package defpackage;

import android.content.Context;
public final class iqc extends sqc {
    public final tqc u0;

    public iqc(tqc tqcVar, Context context, boolean z, int i, nvb nvbVar) {
        super(i, nvbVar, context, z);
        this.u0 = tqcVar;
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
