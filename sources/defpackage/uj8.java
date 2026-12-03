package defpackage;

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;
public final class uj8 {
    public byte a;
    public Object b;
    public Object c;

    public uj8() {
        this.b = DesugarCollections.synchronizedMap(new kra(0));
        this.a = (byte) 0;
    }

    public final void a(String str, y66 y66Var) {
        Map map = (Map) this.b;
        if (!map.containsKey(str)) {
            map.put(str, y66Var);
            if (this.a > 0) {
                new ke9(Looper.getMainLooper(), (byte) 4).post(new wz1(this, y66Var, str, (byte) 4));
                return;
            }
            return;
        }
        nf6.i(my6.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
    }

    public final void b(Bundle bundle) {
        Bundle bundle2;
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            y66 y66Var = (y66) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            y66Var.onCreate(bundle2);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((y66) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    public uj8(int i) {
        this.a = i;
    }
}
