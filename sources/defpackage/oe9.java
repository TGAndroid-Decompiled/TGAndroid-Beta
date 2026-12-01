package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
public final class oe9 {
    public final HashMap a = new HashMap();

    public oe9(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ne9 ne9Var = (ne9) it.next();
            HashMap hashMap = this.a;
            ne9Var.getClass();
            hashMap.put(t63.class, ne9Var.a);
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

    public oe9() {
    }
}
