package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class afa {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final nea d;

    static {
        String str = ghc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public afa(int i, Bundle bundle, long j, nea neaVar) {
        boolean z = true;
        if (neaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        u1f.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (neaVar == null && i < 0) {
            neaVar = new nea(i);
        }
        this.d = neaVar;
    }

    public static afa a(Bundle bundle) {
        nea neaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = ghc.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(nea.d, 1000);
            String string = bundle2.getString(nea.e, "");
            Bundle o2 = ghc.o(bundle2.getBundle(nea.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            neaVar = new nea(string, i2, o2);
        } else if (i != 0) {
            neaVar = new nea(i);
        } else {
            neaVar = null;
        }
        nea neaVar2 = neaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new afa(i, o, j, neaVar2);
    }

    public afa(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
