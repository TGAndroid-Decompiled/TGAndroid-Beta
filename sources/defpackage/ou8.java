package defpackage;

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;
public final class ou8 {
    public byte a;
    public Object b;
    public Object c;

    public ou8() {
        this.b = DesugarCollections.synchronizedMap(new f4b(0));
        this.a = (byte) 0;
    }

    public final void a(String str, eg6 eg6Var) {
        Map map = (Map) this.b;
        if (!map.containsKey(str)) {
            map.put(str, eg6Var);
            if (this.a > 0) {
                new rp9(Looper.getMainLooper(), (byte) 4).post(new v12(this, eg6Var, str, (byte) 4));
                return;
            }
            return;
        }
        to6.k(jz6.p("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
    }

    public final void b(Bundle bundle) {
        Bundle bundle2;
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            eg6 eg6Var = (eg6) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            eg6Var.onCreate(bundle2);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((eg6) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    public ou8(int i) {
        this.a = i;
    }
}
