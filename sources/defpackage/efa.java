package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class efa {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final rea d;

    static {
        String str = mhc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public efa(int i, Bundle bundle, long j, rea reaVar) {
        boolean z = true;
        if (reaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        y1f.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (reaVar == null && i < 0) {
            reaVar = new rea(i);
        }
        this.d = reaVar;
    }

    public static efa a(Bundle bundle) {
        rea reaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = mhc.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(rea.d, 1000);
            String string = bundle2.getString(rea.e, "");
            Bundle o2 = mhc.o(bundle2.getBundle(rea.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            reaVar = new rea(string, i2, o2);
        } else if (i != 0) {
            reaVar = new rea(i);
        } else {
            reaVar = null;
        }
        rea reaVar2 = reaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new efa(i, o, j, reaVar2);
    }

    public efa(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
