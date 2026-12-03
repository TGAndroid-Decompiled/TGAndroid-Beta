package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class sfa {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final ffa d;

    static {
        String str = gic.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public sfa(int i, Bundle bundle, long j, ffa ffaVar) {
        boolean z = true;
        if (ffaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        v2f.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (ffaVar == null && i < 0) {
            ffaVar = new ffa(i);
        }
        this.d = ffaVar;
    }

    public static sfa a(Bundle bundle) {
        ffa ffaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = gic.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(ffa.d, 1000);
            String string = bundle2.getString(ffa.e, "");
            Bundle o2 = gic.o(bundle2.getBundle(ffa.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            ffaVar = new ffa(string, i2, o2);
        } else if (i != 0) {
            ffaVar = new ffa(i);
        } else {
            ffaVar = null;
        }
        ffa ffaVar2 = ffaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new sfa(i, o, j, ffaVar2);
    }

    public sfa(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
