package defpackage;

import android.content.Context;
public final class loc extends uoc {
    public final voc u0;

    public loc(voc vocVar, Context context, boolean z, int i, rtb rtbVar) {
        super(i, rtbVar, context, z);
        this.u0 = vocVar;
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
