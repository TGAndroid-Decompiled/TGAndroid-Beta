package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class n2a implements r2a {
    public final op a;
    public boolean b;
    public Bundle c;
    public final uqb d;

    public n2a(op opVar, bsc bscVar) {
        opVar.getClass();
        this.a = opVar;
        this.d = new uqb(new ah4(bscVar, (byte) 3));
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
            o2a o2aVar = (o2a) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((o2a) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((l2a) entry.getValue()).e.c();
            if (!dy5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
