package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class h0a implements l0a {
    public final bp a;
    public boolean b;
    public Bundle c;
    public final cob d;

    public h0a(bp bpVar, jpc jpcVar) {
        bpVar.getClass();
        this.a = bpVar;
        this.d = new cob(new dg4(jpcVar, (byte) 3));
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
            i0a i0aVar = (i0a) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((i0a) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((f0a) entry.getValue()).e.c();
            if (!yv5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
