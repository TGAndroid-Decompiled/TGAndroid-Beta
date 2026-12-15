package defpackage;

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;
public final class jn8 {
    public byte a;
    public Object b;
    public Object c;

    public jn8() {
        this.b = DesugarCollections.synchronizedMap(new lva(0));
        this.a = (byte) 0;
    }

    public final void a(String str, r96 r96Var) {
        Map map = (Map) this.b;
        if (!map.containsKey(str)) {
            map.put(str, r96Var);
            if (this.a > 0) {
                new ai9(Looper.getMainLooper(), (byte) 4).post(new b02(this, r96Var, str, (byte) 4));
                return;
            }
            return;
        }
        gi6.j(d37.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
    }

    public final void b(Bundle bundle) {
        Bundle bundle2;
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            r96 r96Var = (r96) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            r96Var.onCreate(bundle2);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((r96) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    public jn8(int i) {
        this.a = i;
    }
}
