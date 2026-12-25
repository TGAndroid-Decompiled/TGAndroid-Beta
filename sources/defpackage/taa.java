package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class taa implements xaa {
    public final pq a;
    public boolean b;
    public Bundle c;
    public final wzb d;

    public taa(pq pqVar, m3d m3dVar) {
        pqVar.getClass();
        this.a = pqVar;
        this.d = new wzb(new sl4(m3dVar, (byte) 3));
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
            uaa uaaVar = (uaa) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((uaa) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((raa) entry.getValue()).e.c();
            if (!n46.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
