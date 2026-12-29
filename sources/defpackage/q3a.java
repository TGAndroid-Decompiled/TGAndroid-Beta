package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class q3a implements u3a {
    public final aq a;
    public boolean b;
    public Bundle c;
    public final grb d;

    public q3a(aq aqVar, oif oifVar) {
        aqVar.getClass();
        this.a = aqVar;
        this.d = new grb(new vh4(oifVar, (byte) 3));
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
            r3a r3aVar = (r3a) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((r3a) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((o3a) entry.getValue()).e.c();
            if (!vy5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
