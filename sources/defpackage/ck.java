package defpackage;

import android.content.Context;
public final class ck extends vv7 {
    public final int[] C0;

    public ck(Context context, wue wueVar, int[] iArr) {
        super(context, wueVar);
        this.C0 = iArr;
    }

    @Override
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        if (i2 == 0) {
            return rf6.M0(2131753803, null);
        }
        if (i2 < 10080) {
            return rf6.G(i2 / 1440, "Days", new Object[0]);
        }
        if (i2 < 44640) {
            return rf6.G(i2 / 1440, "Weeks", new Object[0]);
        }
        if (i2 < 525600) {
            return rf6.G(i2 / 10080, "Months", new Object[0]);
        }
        return rf6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
