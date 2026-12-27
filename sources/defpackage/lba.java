package defpackage;

import android.os.Bundle;
import java.util.Map;
public final class lba implements pba {
    public final nq a;
    public boolean b;
    public Bundle c;
    public final w0c d;

    public lba(nq nqVar, doe doeVar) {
        nqVar.getClass();
        this.a = nqVar;
        this.d = new w0c(new nl4(doeVar, (byte) 3));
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
            mba mbaVar = (mba) this.d.getValue();
        }
    }

    @Override
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((mba) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((jba) entry.getValue()).e.c();
            if (!i46.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
