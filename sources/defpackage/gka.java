package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class gka {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final tja d;

    static {
        String str = lbf.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public gka(int i, Bundle bundle, long j, tja tjaVar) {
        boolean z = true;
        if (tjaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        wyh.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (tjaVar == null && i < 0) {
            tjaVar = new tja(i);
        }
        this.d = tjaVar;
    }

    public static gka a(Bundle bundle) {
        tja tjaVar;
        int i = bundle.getInt(e, -1);
        Bundle p = lbf.p(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(tja.d, 1000);
            String string = bundle2.getString(tja.e, "");
            Bundle p2 = lbf.p(bundle2.getBundle(tja.f));
            if (p2 == null) {
                p2 = Bundle.EMPTY;
            }
            tjaVar = new tja(string, i2, p2);
        } else if (i != 0) {
            tjaVar = new tja(i);
        } else {
            tjaVar = null;
        }
        tja tjaVar2 = tjaVar;
        if (p == null) {
            p = Bundle.EMPTY;
        }
        return new gka(i, p, j, tjaVar2);
    }

    public gka(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
