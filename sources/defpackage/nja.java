package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class nja {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final zia d;

    static {
        String str = pmc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public nja(int i, Bundle bundle, long j, zia ziaVar) {
        boolean z = true;
        if (ziaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        m7f.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (ziaVar == null && i < 0) {
            ziaVar = new zia(i);
        }
        this.d = ziaVar;
    }

    public static nja a(Bundle bundle) {
        zia ziaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = pmc.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(zia.d, 1000);
            String string = bundle2.getString(zia.e, "");
            Bundle o2 = pmc.o(bundle2.getBundle(zia.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            ziaVar = new zia(string, i2, o2);
        } else if (i != 0) {
            ziaVar = new zia(i);
        } else {
            ziaVar = null;
        }
        zia ziaVar2 = ziaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new nja(i, o, j, ziaVar2);
    }

    public nja(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
