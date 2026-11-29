package defpackage;

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;
public final class ah8 {
    public byte a;
    public Object b;
    public Object c;

    public ah8() {
        this.b = DesugarCollections.synchronizedMap(new poa(0));
        this.a = (byte) 0;
    }

    public final void a(String str, z46 z46Var) {
        Map map = (Map) this.b;
        if (!map.containsKey(str)) {
            map.put(str, z46Var);
            if (this.a > 0) {
                new tb9(Looper.getMainLooper(), (byte) 4).post(new uz1(this, z46Var, str, (byte) 5));
                return;
            }
            return;
        }
        no5.i(ow6.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
    }

    public final void b(Bundle bundle) {
        Bundle bundle2;
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            z46 z46Var = (z46) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            z46Var.onCreate(bundle2);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((z46) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    public ah8(int i) {
        this.a = i;
    }
}
