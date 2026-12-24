package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class cta {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final psa d;

    static {
        String str = ayc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public cta(int i, Bundle bundle, long j, psa psaVar) {
        boolean z = true;
        if (psaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        alf.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (psaVar == null && i < 0) {
            psaVar = new psa(i);
        }
        this.d = psaVar;
    }

    public static cta a(Bundle bundle) {
        psa psaVar;
        int i = bundle.getInt(e, -1);
        Bundle p = ayc.p(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(psa.d, 1000);
            String string = bundle2.getString(psa.e, "");
            Bundle p2 = ayc.p(bundle2.getBundle(psa.f));
            if (p2 == null) {
                p2 = Bundle.EMPTY;
            }
            psaVar = new psa(string, i2, p2);
        } else if (i != 0) {
            psaVar = new psa(i);
        } else {
            psaVar = null;
        }
        psa psaVar2 = psaVar;
        if (p == null) {
            p = Bundle.EMPTY;
        }
        return new cta(i, p, j, psaVar2);
    }

    public cta(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
