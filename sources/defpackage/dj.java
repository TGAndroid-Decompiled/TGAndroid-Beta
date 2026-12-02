package defpackage;

import android.content.Context;
public final class dj extends fv7 {
    public final int[] z0;

    public dj(Context context, stb stbVar, int[] iArr) {
        super(context, stbVar);
        this.z0 = iArr;
    }

    @Override
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        if (i2 == 0) {
            return pf6.M0(2131748050, null);
        }
        if (i2 < 60) {
            return pf6.G(i2, "Minutes", new Object[0]);
        }
        if (i2 < 1440) {
            return pf6.G(i2 / 60, "Hours", new Object[0]);
        }
        if (i2 < 10080) {
            return pf6.G(i2 / 1440, "Days", new Object[0]);
        }
        if (i2 < 44640) {
            return pf6.G(i2 / 10080, "Weeks", new Object[0]);
        }
        if (i2 < 525600) {
            return pf6.G(i2 / 44640, "Months", new Object[0]);
        }
        return pf6.G(i2 / 525600, "Years", new Object[0]);
    }
}
