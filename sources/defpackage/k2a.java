package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class k2a implements o2a {
    public final op a;
    public boolean b;
    public Bundle c;
    public final nqb d;

    public k2a(op opVar, trc trcVar) {
        opVar.getClass();
        this.a = opVar;
        this.d = new nqb(new yg4(trcVar, (byte) 3));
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
            l2a l2aVar = (l2a) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((l2a) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((i2a) entry.getValue()).e.c();
            if (!by5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
