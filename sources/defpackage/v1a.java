package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class v1a implements z1a {
    public final aq a;
    public boolean b;
    public Bundle c;
    public final yob d;

    public v1a(aq aqVar, ref refVar) {
        aqVar.getClass();
        this.a = aqVar;
        this.d = new yob(new uh4(refVar, (byte) 3));
    }

    public final void a() {
        if (!this.b) {
            Bundle c = this.a.c("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle bundle = new Bundle();
            Bundle bundle2 = this.c;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            if (c != null) {
                bundle.putAll(c);
            }
            this.c = bundle;
            this.b = true;
            w1a w1aVar = (w1a) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((w1a) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((t1a) entry.getValue()).e.c();
            if (!uy5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
