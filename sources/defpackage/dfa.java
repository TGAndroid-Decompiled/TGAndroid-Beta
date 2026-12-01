package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class dfa {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final qea d;

    static {
        String str = jhc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public dfa(int i, Bundle bundle, long j, qea qeaVar) {
        boolean z = true;
        if (qeaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        x1f.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (qeaVar == null && i < 0) {
            qeaVar = new qea(i);
        }
        this.d = qeaVar;
    }

    public static dfa a(Bundle bundle) {
        qea qeaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = jhc.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(qea.d, 1000);
            String string = bundle2.getString(qea.e, "");
            Bundle o2 = jhc.o(bundle2.getBundle(qea.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            qeaVar = new qea(string, i2, o2);
        } else if (i != 0) {
            qeaVar = new qea(i);
        } else {
            qeaVar = null;
        }
        qea qeaVar2 = qeaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new dfa(i, o, j, qeaVar2);
    }

    public dfa(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
