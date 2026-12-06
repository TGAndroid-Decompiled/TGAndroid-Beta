package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class lha {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final yga d;

    static {
        String str = dkc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public lha(int i, Bundle bundle, long j, yga ygaVar) {
        boolean z = true;
        if (ygaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        u4f.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (ygaVar == null && i < 0) {
            ygaVar = new yga(i);
        }
        this.d = ygaVar;
    }

    public static lha a(Bundle bundle) {
        yga ygaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = dkc.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(yga.d, 1000);
            String string = bundle2.getString(yga.e, "");
            Bundle o2 = dkc.o(bundle2.getBundle(yga.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            ygaVar = new yga(string, i2, o2);
        } else if (i != 0) {
            ygaVar = new yga(i);
        } else {
            ygaVar = null;
        }
        yga ygaVar2 = ygaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new lha(i, o, j, ygaVar2);
    }

    public lha(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
