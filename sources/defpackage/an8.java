package defpackage;

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;
public final class an8 {
    public byte a;
    public Object b;
    public Object c;

    public an8() {
        this.b = DesugarCollections.synchronizedMap(new wta(0));
        this.a = (byte) 0;
    }

    public final void a(String str, x96 x96Var) {
        Map map = (Map) this.b;
        if (!map.containsKey(str)) {
            map.put(str, x96Var);
            if (this.a > 0) {
                new gh9(Looper.getMainLooper(), (byte) 4).post(new vz1(this, x96Var, str, (byte) 4));
                return;
            }
            return;
        }
        ji6.l(ss6.q("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
    }

    public final void b(Bundle bundle) {
        Bundle bundle2;
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            x96 x96Var = (x96) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            x96Var.onCreate(bundle2);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((x96) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    public an8(int i) {
        this.a = i;
    }
}
