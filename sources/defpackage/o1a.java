package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class o1a implements Iterable {
    public l1a a;
    public l1a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o1a.equals(java.lang.Object):boolean");
    }

    public l1a h(Object obj) {
        l1a l1aVar = this.a;
        while (l1aVar != null && !l1aVar.a.equals(obj)) {
            l1aVar = l1aVar.c;
        }
        return l1aVar;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            k1a k1aVar = (k1a) it;
            if (k1aVar.hasNext()) {
                i += ((Map.Entry) k1aVar.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        l1a h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (n1a n1aVar : weakHashMap.keySet()) {
                n1aVar.a(h);
            }
        }
        l1a l1aVar = h.d;
        l1a l1aVar2 = h.c;
        if (l1aVar != null) {
            l1aVar.c = l1aVar2;
        } else {
            this.a = l1aVar2;
        }
        l1a l1aVar3 = h.c;
        if (l1aVar3 != null) {
            l1aVar3.d = l1aVar;
        } else {
            this.b = l1aVar;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        k1a k1aVar = new k1a(this.a, this.b, (byte) 0);
        this.c.put(k1aVar, Boolean.FALSE);
        return k1aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            k1a k1aVar = (k1a) it;
            if (k1aVar.hasNext()) {
                sb.append(((Map.Entry) k1aVar.next()).toString());
                if (k1aVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
