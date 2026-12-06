package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class s0a implements w0a {
    public final gp a;
    public boolean b;
    public Bundle c;
    public final kob d;

    public s0a(gp gpVar, qpc qpcVar) {
        gpVar.getClass();
        this.a = gpVar;
        this.d = new kob(new hg4(qpcVar, (byte) 3));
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
            t0a t0aVar = (t0a) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((t0a) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((q0a) entry.getValue()).e.c();
            if (!dw5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
