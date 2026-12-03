package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class tfa {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final gfa d;

    static {
        String str = hic.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public tfa(int i, Bundle bundle, long j, gfa gfaVar) {
        boolean z = true;
        if (gfaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        v2f.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (gfaVar == null && i < 0) {
            gfaVar = new gfa(i);
        }
        this.d = gfaVar;
    }

    public static tfa a(Bundle bundle) {
        gfa gfaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = hic.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(gfa.d, 1000);
            String string = bundle2.getString(gfa.e, "");
            Bundle o2 = hic.o(bundle2.getBundle(gfa.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            gfaVar = new gfa(string, i2, o2);
        } else if (i != 0) {
            gfaVar = new gfa(i);
        } else {
            gfaVar = null;
        }
        gfa gfaVar2 = gfaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new tfa(i, o, j, gfaVar2);
    }

    public tfa(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
