package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class m1a implements Iterable {
    public j1a a;
    public j1a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m1a.equals(java.lang.Object):boolean");
    }

    public j1a h(Object obj) {
        j1a j1aVar = this.a;
        while (j1aVar != null && !j1aVar.a.equals(obj)) {
            j1aVar = j1aVar.c;
        }
        return j1aVar;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            i1a i1aVar = (i1a) it;
            if (i1aVar.hasNext()) {
                i += ((Map.Entry) i1aVar.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        j1a h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (l1a l1aVar : weakHashMap.keySet()) {
                l1aVar.a(h);
            }
        }
        j1a j1aVar = h.d;
        j1a j1aVar2 = h.c;
        if (j1aVar != null) {
            j1aVar.c = j1aVar2;
        } else {
            this.a = j1aVar2;
        }
        j1a j1aVar3 = h.c;
        if (j1aVar3 != null) {
            j1aVar3.d = j1aVar;
        } else {
            this.b = j1aVar;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        i1a i1aVar = new i1a(this.a, this.b, (byte) 0);
        this.c.put(i1aVar, Boolean.FALSE);
        return i1aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            i1a i1aVar = (i1a) it;
            if (i1aVar.hasNext()) {
                sb.append(((Map.Entry) i1aVar.next()).toString());
                if (i1aVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
