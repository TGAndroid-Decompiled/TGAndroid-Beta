package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class hx9 implements lx9 {
    public final oo a;
    public boolean b;
    public Bundle c;
    public final qkb d;

    public hx9(oo ooVar, rlc rlcVar) {
        ooVar.getClass();
        this.a = ooVar;
        this.d = new qkb(new ce4(rlcVar, (byte) 3));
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
            ix9 ix9Var = (ix9) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((ix9) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((fx9) entry.getValue()).e.c();
            if (!xt5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
