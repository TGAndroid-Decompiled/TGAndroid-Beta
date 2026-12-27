package defpackage;

import android.content.Context;
public final class kk extends c68 {
    public final int[] C0;

    public kk(Context context, krd krdVar, int[] iArr) {
        super(context, krdVar);
        this.C0 = iArr;
    }

    @Override
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        if (i2 == 0) {
            return qo6.M0(2131753803, null);
        }
        if (i2 < 10080) {
            return qo6.G(i2 / 1440, "Days", new Object[0]);
        }
        if (i2 < 44640) {
            return qo6.G(i2 / 1440, "Weeks", new Object[0]);
        }
        if (i2 < 525600) {
            return qo6.G(i2 / 10080, "Months", new Object[0]);
        }
        return qo6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
