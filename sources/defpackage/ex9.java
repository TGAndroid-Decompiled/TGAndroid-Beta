package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class ex9 implements Iterable {
    public bx9 a;
    public bx9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ex9.equals(java.lang.Object):boolean");
    }

    public bx9 h(Object obj) {
        bx9 bx9Var = this.a;
        while (bx9Var != null && !bx9Var.a.equals(obj)) {
            bx9Var = bx9Var.c;
        }
        return bx9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            ax9 ax9Var = (ax9) it;
            if (ax9Var.hasNext()) {
                i += ((Map.Entry) ax9Var.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        bx9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (dx9 dx9Var : weakHashMap.keySet()) {
                dx9Var.a(h);
            }
        }
        bx9 bx9Var = h.d;
        bx9 bx9Var2 = h.c;
        if (bx9Var != null) {
            bx9Var.c = bx9Var2;
        } else {
            this.a = bx9Var2;
        }
        bx9 bx9Var3 = h.c;
        if (bx9Var3 != null) {
            bx9Var3.d = bx9Var;
        } else {
            this.b = bx9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        ax9 ax9Var = new ax9(this.a, this.b, (byte) 0);
        this.c.put(ax9Var, Boolean.FALSE);
        return ax9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            ax9 ax9Var = (ax9) it;
            if (ax9Var.hasNext()) {
                sb.append(((Map.Entry) ax9Var.next()).toString());
                if (ax9Var.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
