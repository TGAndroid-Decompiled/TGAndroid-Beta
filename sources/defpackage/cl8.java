package defpackage;

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;
public final class cl8 {
    public byte a;
    public Object b;
    public Object c;

    public cl8() {
        this.b = DesugarCollections.synchronizedMap(new xsa(0));
        this.a = (byte) 0;
    }

    public final void a(String str, j76 j76Var) {
        Map map = (Map) this.b;
        if (!map.containsKey(str)) {
            map.put(str, j76Var);
            if (this.a > 0) {
                new qf9(Looper.getMainLooper(), (byte) 4).post(new wz1(this, j76Var, str, (byte) 4));
                return;
            }
            return;
        }
        zf6.i(wx6.p("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
    }

    public final void b(Bundle bundle) {
        Bundle bundle2;
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            j76 j76Var = (j76) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            j76Var.onCreate(bundle2);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((j76) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    public cl8(int i) {
        this.a = i;
    }
}
