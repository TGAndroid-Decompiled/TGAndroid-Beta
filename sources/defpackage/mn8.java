package defpackage;

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;
public final class mn8 {
    public byte a;
    public Object b;
    public Object c;

    public mn8() {
        this.b = DesugarCollections.synchronizedMap(new ova(0));
        this.a = (byte) 0;
    }

    public final void a(String str, u96 u96Var) {
        Map map = (Map) this.b;
        if (!map.containsKey(str)) {
            map.put(str, u96Var);
            if (this.a > 0) {
                new di9(Looper.getMainLooper(), (byte) 4).post(new b02(this, u96Var, str, (byte) 4));
                return;
            }
            return;
        }
        ji6.j(g37.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
    }

    public final void b(Bundle bundle) {
        Bundle bundle2;
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            u96 u96Var = (u96) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            u96Var.onCreate(bundle2);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((u96) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    public mn8(int i) {
        this.a = i;
    }
}
