package defpackage;

import android.content.Context;
public final class fk extends wy7 {
    public final int[] C0;

    public fk(Context context, wie wieVar, int[] iArr) {
        super(context, wieVar);
        this.C0 = iArr;
    }

    @Override
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        if (i2 == 0) {
            return ki6.M0(2131747941, null);
        }
        if (i2 < 60) {
            return ki6.G(i2, "Minutes", new Object[0]);
        }
        if (i2 < 1440) {
            return ki6.G(i2 / 60, "Hours", new Object[0]);
        }
        if (i2 < 10080) {
            return ki6.G(i2 / 1440, "Days", new Object[0]);
        }
        if (i2 < 44640) {
            return ki6.G(i2 / 10080, "Weeks", new Object[0]);
        }
        if (i2 < 525600) {
            return ki6.G(i2 / 44640, "Months", new Object[0]);
        }
        return ki6.G(i2 / 525600, "Years", new Object[0]);
    }
}
