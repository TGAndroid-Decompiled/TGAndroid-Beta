package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class mla {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final xka d;

    static {
        String str = spc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public mla(int i, Bundle bundle, long j, xka xkaVar) {
        boolean z = true;
        if (xkaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        vaf.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (xkaVar == null && i < 0) {
            xkaVar = new xka(i);
        }
        this.d = xkaVar;
    }

    public static mla a(Bundle bundle) {
        xka xkaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = spc.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(xka.d, 1000);
            String string = bundle2.getString(xka.e, "");
            Bundle o2 = spc.o(bundle2.getBundle(xka.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            xkaVar = new xka(string, i2, o2);
        } else if (i != 0) {
            xkaVar = new xka(i);
        } else {
            xkaVar = null;
        }
        xka xkaVar2 = xkaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new mla(i, o, j, xkaVar2);
    }

    public mla(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
