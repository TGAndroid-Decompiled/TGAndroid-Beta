package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class hv9 implements Iterable {
    public ev9 a;
    public ev9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hv9.equals(java.lang.Object):boolean");
    }

    public ev9 h(Object obj) {
        ev9 ev9Var = this.a;
        while (ev9Var != null && !ev9Var.a.equals(obj)) {
            ev9Var = ev9Var.c;
        }
        return ev9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            dv9 dv9Var = (dv9) it;
            if (dv9Var.hasNext()) {
                i += ((Map.Entry) dv9Var.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        ev9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (gv9 gv9Var : weakHashMap.keySet()) {
                gv9Var.a(h);
            }
        }
        ev9 ev9Var = h.d;
        ev9 ev9Var2 = h.c;
        if (ev9Var != null) {
            ev9Var.c = ev9Var2;
        } else {
            this.a = ev9Var2;
        }
        ev9 ev9Var3 = h.c;
        if (ev9Var3 != null) {
            ev9Var3.d = ev9Var;
        } else {
            this.b = ev9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        dv9 dv9Var = new dv9(this.a, this.b, (byte) 0);
        this.c.put(dv9Var, Boolean.FALSE);
        return dv9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            dv9 dv9Var = (dv9) it;
            if (dv9Var.hasNext()) {
                sb.append(((Map.Entry) dv9Var.next()).toString());
                if (dv9Var.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
