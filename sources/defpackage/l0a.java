package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class l0a implements Iterable {
    public i0a a;
    public i0a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0a.equals(java.lang.Object):boolean");
    }

    public i0a h(Object obj) {
        i0a i0aVar = this.a;
        while (i0aVar != null && !i0aVar.a.equals(obj)) {
            i0aVar = i0aVar.c;
        }
        return i0aVar;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            h0a h0aVar = (h0a) it;
            if (h0aVar.hasNext()) {
                i += ((Map.Entry) h0aVar.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        i0a h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (k0a k0aVar : weakHashMap.keySet()) {
                k0aVar.a(h);
            }
        }
        i0a i0aVar = h.d;
        i0a i0aVar2 = h.c;
        if (i0aVar != null) {
            i0aVar.c = i0aVar2;
        } else {
            this.a = i0aVar2;
        }
        i0a i0aVar3 = h.c;
        if (i0aVar3 != null) {
            i0aVar3.d = i0aVar;
        } else {
            this.b = i0aVar;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        h0a h0aVar = new h0a(this.a, this.b, (byte) 0);
        this.c.put(h0aVar, Boolean.FALSE);
        return h0aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            h0a h0aVar = (h0a) it;
            if (h0aVar.hasNext()) {
                sb.append(((Map.Entry) h0aVar.next()).toString());
                if (h0aVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
