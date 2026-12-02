package defpackage;

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;
public final class vj8 {
    public byte a;
    public Object b;
    public Object c;

    public vj8() {
        this.b = DesugarCollections.synchronizedMap(new lra(0));
        this.a = (byte) 0;
    }

    public final void a(String str, z66 z66Var) {
        Map map = (Map) this.b;
        if (!map.containsKey(str)) {
            map.put(str, z66Var);
            if (this.a > 0) {
                new le9(Looper.getMainLooper(), (byte) 4).post(new wz1(this, z66Var, str, (byte) 4));
                return;
            }
            return;
        }
        of6.i(ny6.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
    }

    public final void b(Bundle bundle) {
        Bundle bundle2;
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            z66 z66Var = (z66) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            z66Var.onCreate(bundle2);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((z66) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    public vj8(int i) {
        this.a = i;
    }
}
