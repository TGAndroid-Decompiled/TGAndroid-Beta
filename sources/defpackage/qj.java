package defpackage;

import android.content.Context;
public final class qj extends uz7 {
    public final int[] z0;

    public qj(Context context, k0c k0cVar, int[] iArr) {
        super(context, k0cVar);
        this.z0 = iArr;
    }

    @Override
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        if (i2 == 0) {
            return wi6.M0(2131747969, null);
        }
        if (i2 < 60) {
            return wi6.G(i2, "Minutes", new Object[0]);
        }
        if (i2 < 1440) {
            return wi6.G(i2 / 60, "Hours", new Object[0]);
        }
        if (i2 < 10080) {
            return wi6.G(i2 / 1440, "Days", new Object[0]);
        }
        if (i2 < 44640) {
            return wi6.G(i2 / 10080, "Weeks", new Object[0]);
        }
        if (i2 < 525600) {
            return wi6.G(i2 / 44640, "Months", new Object[0]);
        }
        return wi6.G(i2 / 525600, "Years", new Object[0]);
    }
}
