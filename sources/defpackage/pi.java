package defpackage;

import android.content.Context;
public final class pi extends cs7 {
    public final int[] z0;

    public pi(Context context, kqb kqbVar, int[] iArr) {
        super(context, kqbVar);
        this.z0 = iArr;
    }

    @Override
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        if (i2 == 0) {
            return sc6.M0(2131753834, null);
        }
        if (i2 < 10080) {
            return sc6.G(i2 / 1440, "Days", new Object[0]);
        }
        if (i2 < 44640) {
            return sc6.G(i2 / 1440, "Weeks", new Object[0]);
        }
        if (i2 < 525600) {
            return sc6.G(i2 / 10080, "Months", new Object[0]);
        }
        return sc6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
