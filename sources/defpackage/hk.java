package defpackage;

import android.content.Context;
public final class hk extends vv7 {
    public final int[] C0;

    public hk(Context context, wue wueVar, int[] iArr) {
        super(context, wueVar);
        this.C0 = iArr;
    }

    @Override
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        if (i2 == 0) {
            return rf6.M0(2131747908, null);
        }
        if (i2 < 60) {
            return rf6.G(i2, "Minutes", new Object[0]);
        }
        if (i2 < 1440) {
            return rf6.G(i2 / 60, "Hours", new Object[0]);
        }
        if (i2 < 10080) {
            return rf6.G(i2 / 1440, "Days", new Object[0]);
        }
        if (i2 < 44640) {
            return rf6.G(i2 / 10080, "Weeks", new Object[0]);
        }
        if (i2 < 525600) {
            return rf6.G(i2 / 44640, "Months", new Object[0]);
        }
        return rf6.G(i2 / 525600, "Years", new Object[0]);
    }
}
