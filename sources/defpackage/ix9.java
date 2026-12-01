package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class ix9 implements Iterable {
    public fx9 a;
    public fx9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix9.equals(java.lang.Object):boolean");
    }

    public fx9 h(Object obj) {
        fx9 fx9Var = this.a;
        while (fx9Var != null && !fx9Var.a.equals(obj)) {
            fx9Var = fx9Var.c;
        }
        return fx9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            ex9 ex9Var = (ex9) it;
            if (ex9Var.hasNext()) {
                i += ((Map.Entry) ex9Var.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        fx9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (hx9 hx9Var : weakHashMap.keySet()) {
                hx9Var.a(h);
            }
        }
        fx9 fx9Var = h.d;
        fx9 fx9Var2 = h.c;
        if (fx9Var != null) {
            fx9Var.c = fx9Var2;
        } else {
            this.a = fx9Var2;
        }
        fx9 fx9Var3 = h.c;
        if (fx9Var3 != null) {
            fx9Var3.d = fx9Var;
        } else {
            this.b = fx9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        ex9 ex9Var = new ex9(this.a, this.b, (byte) 0);
        this.c.put(ex9Var, Boolean.FALSE);
        return ex9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            ex9 ex9Var = (ex9) it;
            if (ex9Var.hasNext()) {
                sb.append(((Map.Entry) ex9Var.next()).toString());
                if (ex9Var.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
