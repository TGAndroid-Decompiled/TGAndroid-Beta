package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
public final class gc9 {
    public final HashMap a;

    public gc9(Set set) {
        this.a = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            fc9 fc9Var = (fc9) it.next();
            HashMap hashMap = this.a;
            fc9Var.getClass();
            hashMap.put(w53.class, fc9Var.a);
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

    public gc9(byte b) {
        switch (b) {
            case 2:
                this.a = new HashMap();
                return;
            default:
                this.a = new HashMap();
                return;
        }
    }
}
