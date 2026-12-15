package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class jja {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final via d;

    static {
        String str = gmc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public jja(int i, Bundle bundle, long j, via viaVar) {
        boolean z = true;
        if (viaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        a7f.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (viaVar == null && i < 0) {
            viaVar = new via(i);
        }
        this.d = viaVar;
    }

    public static jja a(Bundle bundle) {
        via viaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = gmc.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(via.d, 1000);
            String string = bundle2.getString(via.e, "");
            Bundle o2 = gmc.o(bundle2.getBundle(via.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            viaVar = new via(string, i2, o2);
        } else if (i != 0) {
            viaVar = new via(i);
        } else {
            viaVar = null;
        }
        via viaVar2 = viaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new jja(i, o, j, viaVar2);
    }

    public jja(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
