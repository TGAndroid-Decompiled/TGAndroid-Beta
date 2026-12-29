package defpackage;

import android.content.Context;
public final class gjf extends pjf {
    public final qjf y0;

    public gjf(qjf qjfVar, Context context, boolean z, int i, ule uleVar) {
        super(i, uleVar, context, z);
        this.y0 = qjfVar;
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
