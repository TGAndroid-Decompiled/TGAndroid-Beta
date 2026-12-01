package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
public final class re9 {
    public final HashMap a = new HashMap();

    public re9(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            qe9 qe9Var = (qe9) it.next();
            HashMap hashMap = this.a;
            qe9Var.getClass();
            hashMap.put(t63.class, qe9Var.a);
        }
    }

    public final void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) this.a.remove(runnable);
        if (runnable2 != null) {
            gl.r(runnable2);
        }
    }

    public final void b() {
        HashMap hashMap = this.a;
        for (Map.Entry entry : hashMap.entrySet()) {
            gl.r((Runnable) entry.getValue());
        }
        hashMap.clear();
    }

    public re9() {
    }
}
