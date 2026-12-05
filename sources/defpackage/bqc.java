package defpackage;

import android.content.Context;
public final class bqc extends lqc {
    public final mqc u0;

    public bqc(mqc mqcVar, Context context, boolean z, int i, hvb hvbVar) {
        super(i, hvbVar, context, z);
        this.u0 = mqcVar;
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
        this.u0.y(i3, z);
    }
}
