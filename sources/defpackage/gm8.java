package defpackage;

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;
public final class gm8 {
    public byte a;
    public Object b;
    public Object c;

    public gm8() {
        this.b = DesugarCollections.synchronizedMap(new aua(0));
        this.a = (byte) 0;
    }

    public final void a(String str, t86 t86Var) {
        Map map = (Map) this.b;
        if (!map.containsKey(str)) {
            map.put(str, t86Var);
            if (this.a > 0) {
                new vg9(Looper.getMainLooper(), (byte) 4).post(new b02(this, t86Var, str, (byte) 4));
                return;
            }
            return;
        }
        ih6.i(xz6.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
    }

    public final void b(Bundle bundle) {
        Bundle bundle2;
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            t86 t86Var = (t86) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            t86Var.onCreate(bundle2);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((t86) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    public gm8(int i) {
        this.a = i;
    }
}
