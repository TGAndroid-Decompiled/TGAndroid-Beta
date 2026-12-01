package defpackage;

import android.content.Context;
public final class rnc extends aoc {
    public final boc u0;

    public rnc(boc bocVar, Context context, boolean z, int i, atb atbVar) {
        super(i, atbVar, context, z);
        this.u0 = bocVar;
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
