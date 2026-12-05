package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class fz9 implements Iterable {
    public cz9 a;
    public cz9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fz9.equals(java.lang.Object):boolean");
    }

    public cz9 h(Object obj) {
        cz9 cz9Var = this.a;
        while (cz9Var != null && !cz9Var.a.equals(obj)) {
            cz9Var = cz9Var.c;
        }
        return cz9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            bz9 bz9Var = (bz9) it;
            if (bz9Var.hasNext()) {
                i += ((Map.Entry) bz9Var.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        cz9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (ez9 ez9Var : weakHashMap.keySet()) {
                ez9Var.a(h);
            }
        }
        cz9 cz9Var = h.d;
        cz9 cz9Var2 = h.c;
        if (cz9Var != null) {
            cz9Var.c = cz9Var2;
        } else {
            this.a = cz9Var2;
        }
        cz9 cz9Var3 = h.c;
        if (cz9Var3 != null) {
            cz9Var3.d = cz9Var;
        } else {
            this.b = cz9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        bz9 bz9Var = new bz9(this.a, this.b, (byte) 0);
        this.c.put(bz9Var, Boolean.FALSE);
        return bz9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            bz9 bz9Var = (bz9) it;
            if (bz9Var.hasNext()) {
                sb.append(((Map.Entry) bz9Var.next()).toString());
                if (bz9Var.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
