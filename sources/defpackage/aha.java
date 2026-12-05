package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class aha {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final nga d;

    static {
        String str = wjc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public aha(int i, Bundle bundle, long j, nga ngaVar) {
        boolean z = true;
        if (ngaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        q4f.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (ngaVar == null && i < 0) {
            ngaVar = new nga(i);
        }
        this.d = ngaVar;
    }

    public static aha a(Bundle bundle) {
        nga ngaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = wjc.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(nga.d, 1000);
            String string = bundle2.getString(nga.e, "");
            Bundle o2 = wjc.o(bundle2.getBundle(nga.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            ngaVar = new nga(string, i2, o2);
        } else if (i != 0) {
            ngaVar = new nga(i);
        } else {
            ngaVar = null;
        }
        nga ngaVar2 = ngaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new aha(i, o, j, ngaVar2);
    }

    public aha(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
