package defpackage;

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;
public final class qm8 {
    public byte a;
    public Object b;
    public Object c;

    public qm8() {
        this.b = DesugarCollections.synchronizedMap(new hua(0));
        this.a = (byte) 0;
    }

    public final void a(String str, v86 v86Var) {
        Map map = (Map) this.b;
        if (!map.containsKey(str)) {
            map.put(str, v86Var);
            if (this.a > 0) {
                new eh9(Looper.getMainLooper(), (byte) 4).post(new f02(this, v86Var, str, (byte) 4));
                return;
            }
            return;
        }
        jh6.j(j07.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
    }

    public final void b(Bundle bundle) {
        Bundle bundle2;
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            v86 v86Var = (v86) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            v86Var.onCreate(bundle2);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((v86) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    public qm8(int i) {
        this.a = i;
    }
}
