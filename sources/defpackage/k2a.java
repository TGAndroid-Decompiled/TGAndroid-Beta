package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class k2a implements Iterable {
    public h2a a;
    public h2a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public h2a c(Object obj) {
        h2a h2aVar = this.a;
        while (h2aVar != null && !h2aVar.a.equals(obj)) {
            h2aVar = h2aVar.c;
        }
        return h2aVar;
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2a.equals(java.lang.Object):boolean");
    }

    public Object g(Object obj) {
        h2a c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (j2a j2aVar : weakHashMap.keySet()) {
                j2aVar.a(c);
            }
        }
        h2a h2aVar = c.d;
        h2a h2aVar2 = c.c;
        if (h2aVar != null) {
            h2aVar.c = h2aVar2;
        } else {
            this.a = h2aVar2;
        }
        h2a h2aVar3 = c.c;
        if (h2aVar3 != null) {
            h2aVar3.d = h2aVar;
        } else {
            this.b = h2aVar;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            g2a g2aVar = (g2a) it;
            if (g2aVar.hasNext()) {
                i += ((Map.Entry) g2aVar.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    @Override
    public final Iterator iterator() {
        g2a g2aVar = new g2a(this.a, this.b, (byte) 0);
        this.c.put(g2aVar, Boolean.FALSE);
        return g2aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            g2a g2aVar = (g2a) it;
            if (g2aVar.hasNext()) {
                sb.append(((Map.Entry) g2aVar.next()).toString());
                if (g2aVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
