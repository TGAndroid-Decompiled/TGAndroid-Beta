package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class gia {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final tha d;

    static {
        String str = wkc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public gia(int i, Bundle bundle, long j, tha thaVar) {
        boolean z = true;
        if (thaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        p5f.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (thaVar == null && i < 0) {
            thaVar = new tha(i);
        }
        this.d = thaVar;
    }

    public static gia a(Bundle bundle) {
        tha thaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = wkc.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(tha.d, 1000);
            String string = bundle2.getString(tha.e, "");
            Bundle o2 = wkc.o(bundle2.getBundle(tha.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            thaVar = new tha(string, i2, o2);
        } else if (i != 0) {
            thaVar = new tha(i);
        } else {
            thaVar = null;
        }
        tha thaVar2 = thaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new gia(i, o, j, thaVar2);
    }

    public gia(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
