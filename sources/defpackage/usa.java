package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class usa {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final hsa d;

    static {
        String str = ghe.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public usa(int i, Bundle bundle, long j, hsa hsaVar) {
        boolean z = true;
        if (hsaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        i4h.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (hsaVar == null && i < 0) {
            hsaVar = new hsa(i);
        }
        this.d = hsaVar;
    }

    public static usa a(Bundle bundle) {
        hsa hsaVar;
        int i = bundle.getInt(e, -1);
        Bundle p = ghe.p(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(hsa.d, 1000);
            String string = bundle2.getString(hsa.e, "");
            Bundle p2 = ghe.p(bundle2.getBundle(hsa.f));
            if (p2 == null) {
                p2 = Bundle.EMPTY;
            }
            hsaVar = new hsa(string, i2, p2);
        } else if (i != 0) {
            hsaVar = new hsa(i);
        } else {
            hsaVar = null;
        }
        hsa hsaVar2 = hsaVar;
        if (p == null) {
            p = Bundle.EMPTY;
        }
        return new usa(i, p, j, hsaVar2);
    }

    public usa(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
