package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class jy9 implements ny9 {
    public final no a;
    public boolean b;
    public Bundle c;
    public final vlb d;

    public jy9(no noVar, vmc vmcVar) {
        noVar.getClass();
        this.a = noVar;
        this.d = new vlb(new ye4(vmcVar, (byte) 3));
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
            ky9 ky9Var = (ky9) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((ky9) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((hy9) entry.getValue()).e.c();
            if (!vu5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
