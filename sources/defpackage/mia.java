package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class mia {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final zha d;

    static {
        String str = t7f.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public mia(int i, Bundle bundle, long j, zha zhaVar) {
        boolean z = true;
        if (zhaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        evh.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (zhaVar == null && i < 0) {
            zhaVar = new zha(i);
        }
        this.d = zhaVar;
    }

    public static mia a(Bundle bundle) {
        zha zhaVar;
        int i = bundle.getInt(e, -1);
        Bundle p = t7f.p(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(zha.d, 1000);
            String string = bundle2.getString(zha.e, "");
            Bundle p2 = t7f.p(bundle2.getBundle(zha.f));
            if (p2 == null) {
                p2 = Bundle.EMPTY;
            }
            zhaVar = new zha(string, i2, p2);
        } else if (i != 0) {
            zhaVar = new zha(i);
        } else {
            zhaVar = null;
        }
        zha zhaVar2 = zhaVar;
        if (p == null) {
            p = Bundle.EMPTY;
        }
        return new mia(i, p, j, zhaVar2);
    }

    public mia(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
