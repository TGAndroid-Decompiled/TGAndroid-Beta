package defpackage;

import android.content.Context;
public final class jff extends sff {
    public final tff y0;

    public jff(tff tffVar, Context context, boolean z, int i, wie wieVar) {
        super(i, wieVar, context, z);
        this.y0 = tffVar;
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
