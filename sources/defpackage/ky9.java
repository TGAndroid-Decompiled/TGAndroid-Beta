package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class ky9 implements oy9 {
    public final no a;
    public boolean b;
    public Bundle c;
    public final wlb d;

    public ky9(no noVar, zmc zmcVar) {
        noVar.getClass();
        this.a = noVar;
        this.d = new wlb(new xe4(zmcVar, (byte) 3));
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
            ly9 ly9Var = (ly9) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((ly9) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((iy9) entry.getValue()).e.c();
            if (!uu5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
