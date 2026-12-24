package defpackage;

import android.content.Context;
public final class rk extends h68 {
    public final int[] C0;

    public rk(Context context, h8c h8cVar, int[] iArr) {
        super(context, h8cVar);
        this.C0 = iArr;
    }

    @Override
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        if (i2 == 0) {
            return xo6.M0(2131747938, null);
        }
        if (i2 < 60) {
            return xo6.G(i2, "Minutes", new Object[0]);
        }
        if (i2 < 1440) {
            return xo6.G(i2 / 60, "Hours", new Object[0]);
        }
        if (i2 < 10080) {
            return xo6.G(i2 / 1440, "Days", new Object[0]);
        }
        if (i2 < 44640) {
            return xo6.G(i2 / 10080, "Weeks", new Object[0]);
        }
        if (i2 < 525600) {
            return xo6.G(i2 / 44640, "Months", new Object[0]);
        }
        return xo6.G(i2 / 525600, "Years", new Object[0]);
    }
}
