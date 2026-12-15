package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class mja {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final yia d;

    static {
        String str = nmc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public mja(int i, Bundle bundle, long j, yia yiaVar) {
        boolean z = true;
        if (yiaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        k7f.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (yiaVar == null && i < 0) {
            yiaVar = new yia(i);
        }
        this.d = yiaVar;
    }

    public static mja a(Bundle bundle) {
        yia yiaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = nmc.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(yia.d, 1000);
            String string = bundle2.getString(yia.e, "");
            Bundle o2 = nmc.o(bundle2.getBundle(yia.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            yiaVar = new yia(string, i2, o2);
        } else if (i != 0) {
            yiaVar = new yia(i);
        } else {
            yiaVar = null;
        }
        yia yiaVar2 = yiaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new mja(i, o, j, yiaVar2);
    }

    public mja(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
