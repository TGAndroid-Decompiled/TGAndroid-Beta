package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
public final class lra {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final yqa d;

    static {
        String str = ovc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public lra(int i, Bundle bundle, long j, yqa yqaVar) {
        boolean z = true;
        if (yqaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        nif.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (yqaVar == null && i < 0) {
            yqaVar = new yqa(i);
        }
        this.d = yqaVar;
    }

    public static lra a(Bundle bundle) {
        yqa yqaVar;
        int i = bundle.getInt(e, -1);
        Bundle p = ovc.p(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(yqa.d, 1000);
            String string = bundle2.getString(yqa.e, "");
            Bundle p2 = ovc.p(bundle2.getBundle(yqa.f));
            if (p2 == null) {
                p2 = Bundle.EMPTY;
            }
            yqaVar = new yqa(string, i2, p2);
        } else if (i != 0) {
            yqaVar = new yqa(i);
        } else {
            yqaVar = null;
        }
        yqa yqaVar2 = yqaVar;
        if (p == null) {
            p = Bundle.EMPTY;
        }
        return new lra(i, p, j, yqaVar2);
    }

    public lra(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
