package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class sx9 implements wx9 {
    public final cq a;
    public boolean b;
    public Bundle c;
    public final vjb d;

    public sx9(cq cqVar, sqf sqfVar) {
        cqVar.getClass();
        this.a = cqVar;
        this.d = new vjb(new rf4(sqfVar, (byte) 3));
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
            tx9 tx9Var = (tx9) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((tx9) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((qx9) entry.getValue()).e.c();
            if (!lv5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
