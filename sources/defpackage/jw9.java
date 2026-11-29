package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class jw9 implements nw9 {
    public final op a;
    public boolean b;
    public Bundle c;
    public final tjb d;

    public jw9(op opVar, vkc vkcVar) {
        opVar.getClass();
        this.a = opVar;
        this.d = new tjb(new de4(vkcVar, (byte) 3));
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
            kw9 kw9Var = (kw9) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((kw9) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((hw9) entry.getValue()).e.c();
            if (!pt5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
