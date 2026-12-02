package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class az9 implements ez9 {
    public final ap a;
    public boolean b;
    public Bundle c;
    public final pmb d;

    public az9(ap apVar, unc uncVar) {
        apVar.getClass();
        this.a = apVar;
        this.d = new pmb(new tf4(uncVar, (byte) 3));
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
            bz9 bz9Var = (bz9) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((bz9) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((yy9) entry.getValue()).e.c();
            if (!pv5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
