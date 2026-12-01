package defpackage;

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;
public final class dj8 {
    public byte a;
    public Object b;
    public Object c;

    public dj8() {
        this.b = DesugarCollections.synchronizedMap(new uqa(0));
        this.a = (byte) 0;
    }

    public final void a(String str, f66 f66Var) {
        Map map = (Map) this.b;
        if (!map.containsKey(str)) {
            map.put(str, f66Var);
            if (this.a > 0) {
                new ud9(Looper.getMainLooper(), (byte) 4).post(new jz1(this, f66Var, str, (byte) 4));
                return;
            }
            return;
        }
        ue6.j(sw6.p("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
    }

    public final void b(Bundle bundle) {
        Bundle bundle2;
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            f66 f66Var = (f66) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            f66Var.onCreate(bundle2);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((f66) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    public dj8(int i) {
        this.a = i;
    }
}
