package defpackage;

import android.content.Context;
public final class kj extends py7 {
    public final int[] z0;

    public kj(Context context, ayb aybVar, int[] iArr) {
        super(context, aybVar);
        this.z0 = iArr;
    }

    @Override
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        if (i2 == 0) {
            return ii6.M0(2131753835, null);
        }
        if (i2 < 10080) {
            return ii6.G(i2 / 1440, "Days", new Object[0]);
        }
        if (i2 < 44640) {
            return ii6.G(i2 / 1440, "Weeks", new Object[0]);
        }
        if (i2 < 525600) {
            return ii6.G(i2 / 10080, "Months", new Object[0]);
        }
        return ii6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
