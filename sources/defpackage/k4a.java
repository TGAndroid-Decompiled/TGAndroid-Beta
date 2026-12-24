package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class k4a implements o4a {
    public final op a;
    public boolean b;
    public Bundle c;
    public final gtb d;

    public k4a(op opVar, mvc mvcVar) {
        opVar.getClass();
        this.a = opVar;
        this.d = new gtb(new yg4(mvcVar, (byte) 3));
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
            l4a l4aVar = (l4a) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((l4a) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((i4a) entry.getValue()).e.c();
            if (!ry5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
