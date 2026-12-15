package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class l1a implements Iterable {
    public i1a a;
    public i1a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l1a.equals(java.lang.Object):boolean");
    }

    public i1a h(Object obj) {
        i1a i1aVar = this.a;
        while (i1aVar != null && !i1aVar.a.equals(obj)) {
            i1aVar = i1aVar.c;
        }
        return i1aVar;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            h1a h1aVar = (h1a) it;
            if (h1aVar.hasNext()) {
                i += ((Map.Entry) h1aVar.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        i1a h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (k1a k1aVar : weakHashMap.keySet()) {
                k1aVar.a(h);
            }
        }
        i1a i1aVar = h.d;
        i1a i1aVar2 = h.c;
        if (i1aVar != null) {
            i1aVar.c = i1aVar2;
        } else {
            this.a = i1aVar2;
        }
        i1a i1aVar3 = h.c;
        if (i1aVar3 != null) {
            i1aVar3.d = i1aVar;
        } else {
            this.b = i1aVar;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        h1a h1aVar = new h1a(this.a, this.b, (byte) 0);
        this.c.put(h1aVar, Boolean.FALSE);
        return h1aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            h1a h1aVar = (h1a) it;
            if (h1aVar.hasNext()) {
                sb.append(((Map.Entry) h1aVar.next()).toString());
                if (h1aVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
