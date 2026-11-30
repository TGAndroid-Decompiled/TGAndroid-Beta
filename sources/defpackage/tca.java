package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class tca {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final gca d;

    static {
        String str = xec.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public tca(int i, Bundle bundle, long j, gca gcaVar) {
        boolean z = true;
        if (gcaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        yye.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (gcaVar == null && i < 0) {
            gcaVar = new gca(i);
        }
        this.d = gcaVar;
    }

    public static tca a(Bundle bundle) {
        gca gcaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = xec.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(gca.d, 1000);
            String string = bundle2.getString(gca.e, "");
            Bundle o2 = xec.o(bundle2.getBundle(gca.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            gcaVar = new gca(string, i2, o2);
        } else if (i != 0) {
            gcaVar = new gca(i);
        } else {
            gcaVar = null;
        }
        gca gcaVar2 = gcaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new tca(i, o, j, gcaVar2);
    }

    public tca(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
