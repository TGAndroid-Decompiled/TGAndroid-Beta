package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class faa implements jaa {
    public final pp a;
    public boolean b;
    public Bundle c;
    public final bzb d;

    public faa(pp ppVar, n2d n2dVar) {
        ppVar.getClass();
        this.a = ppVar;
        this.d = new bzb(new qk4(n2dVar, (byte) 3));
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
            gaa gaaVar = (gaa) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((gaa) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((daa) entry.getValue()).e.c();
            if (!j36.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
