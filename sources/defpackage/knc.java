package defpackage;

import android.content.Context;
public final class knc extends tnc {
    public final unc u0;

    public knc(unc uncVar, Context context, boolean z, int i, vsb vsbVar) {
        super(i, vsbVar, context, z);
        this.u0 = uncVar;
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
