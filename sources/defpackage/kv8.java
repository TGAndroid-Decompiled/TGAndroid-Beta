package defpackage;

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;
public final class kv8 {
    public byte a;
    public Object b;
    public Object c;

    public kv8() {
        this.b = DesugarCollections.synchronizedMap(new x4b(0));
        this.a = (byte) 0;
    }

    public final void a(String str, zf6 zf6Var) {
        Map map = (Map) this.b;
        if (!map.containsKey(str)) {
            map.put(str, zf6Var);
            if (this.a > 0) {
                new lq9(Looper.getMainLooper(), (byte) 4).post(new q12(this, zf6Var, str, (byte) 4));
                return;
            }
            return;
        }
        po6.j(qz6.p("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
    }

    public final void b(Bundle bundle) {
        Bundle bundle2;
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            zf6 zf6Var = (zf6) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            zf6Var.onCreate(bundle2);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((zf6) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    public kv8(int i) {
        this.a = i;
    }
}
