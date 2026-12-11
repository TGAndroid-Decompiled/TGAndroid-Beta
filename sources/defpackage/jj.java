package defpackage;

import android.content.Context;
public final class jj extends ox7 {
    public final int[] z0;

    public jj(Context context, ewb ewbVar, int[] iArr) {
        super(context, ewbVar);
        this.z0 = iArr;
    }

    @Override
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        if (i2 == 0) {
            return jh6.M0(2131753835, null);
        }
        if (i2 < 10080) {
            return jh6.G(i2 / 1440, "Days", new Object[0]);
        }
        if (i2 < 44640) {
            return jh6.G(i2 / 1440, "Weeks", new Object[0]);
        }
        if (i2 < 525600) {
            return jh6.G(i2 / 10080, "Months", new Object[0]);
        }
        return jh6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
