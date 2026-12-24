package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class h3a implements Iterable {
    public e3a a;
    public e3a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public e3a c(Object obj) {
        e3a e3aVar = this.a;
        while (e3aVar != null && !e3aVar.a.equals(obj)) {
            e3aVar = e3aVar.c;
        }
        return e3aVar;
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3a.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            d3a d3aVar = (d3a) it;
            if (d3aVar.hasNext()) {
                i += ((Map.Entry) d3aVar.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        e3a c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (g3a g3aVar : weakHashMap.keySet()) {
                g3aVar.a(c);
            }
        }
        e3a e3aVar = c.d;
        e3a e3aVar2 = c.c;
        if (e3aVar != null) {
            e3aVar.c = e3aVar2;
        } else {
            this.a = e3aVar2;
        }
        e3a e3aVar3 = c.c;
        if (e3aVar3 != null) {
            e3aVar3.d = e3aVar;
        } else {
            this.b = e3aVar;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    @Override
    public final Iterator iterator() {
        d3a d3aVar = new d3a(this.a, this.b, (byte) 0);
        this.c.put(d3aVar, Boolean.FALSE);
        return d3aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            d3a d3aVar = (d3a) it;
            if (d3aVar.hasNext()) {
                sb.append(((Map.Entry) d3aVar.next()).toString());
                if (d3aVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
