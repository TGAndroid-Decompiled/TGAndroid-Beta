package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class hx9 implements Iterable {
    public ex9 a;
    public ex9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx9.equals(java.lang.Object):boolean");
    }

    public ex9 h(Object obj) {
        ex9 ex9Var = this.a;
        while (ex9Var != null && !ex9Var.a.equals(obj)) {
            ex9Var = ex9Var.c;
        }
        return ex9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            dx9 dx9Var = (dx9) it;
            if (dx9Var.hasNext()) {
                i += ((Map.Entry) dx9Var.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        ex9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (gx9 gx9Var : weakHashMap.keySet()) {
                gx9Var.a(h);
            }
        }
        ex9 ex9Var = h.d;
        ex9 ex9Var2 = h.c;
        if (ex9Var != null) {
            ex9Var.c = ex9Var2;
        } else {
            this.a = ex9Var2;
        }
        ex9 ex9Var3 = h.c;
        if (ex9Var3 != null) {
            ex9Var3.d = ex9Var;
        } else {
            this.b = ex9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        dx9 dx9Var = new dx9(this.a, this.b, (byte) 0);
        this.c.put(dx9Var, Boolean.FALSE);
        return dx9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            dx9 dx9Var = (dx9) it;
            if (dx9Var.hasNext()) {
                sb.append(((Map.Entry) dx9Var.next()).toString());
                if (dx9Var.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
