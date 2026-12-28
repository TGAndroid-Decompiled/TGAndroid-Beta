package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class r0a implements Iterable {
    public o0a a;
    public o0a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public o0a c(Object obj) {
        o0a o0aVar = this.a;
        while (o0aVar != null && !o0aVar.a.equals(obj)) {
            o0aVar = o0aVar.c;
        }
        return o0aVar;
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r0a.equals(java.lang.Object):boolean");
    }

    public Object g(Object obj) {
        o0a c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (q0a q0aVar : weakHashMap.keySet()) {
                q0aVar.a(c);
            }
        }
        o0a o0aVar = c.d;
        o0a o0aVar2 = c.c;
        if (o0aVar != null) {
            o0aVar.c = o0aVar2;
        } else {
            this.a = o0aVar2;
        }
        o0a o0aVar3 = c.c;
        if (o0aVar3 != null) {
            o0aVar3.d = o0aVar;
        } else {
            this.b = o0aVar;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            n0a n0aVar = (n0a) it;
            if (n0aVar.hasNext()) {
                i += ((Map.Entry) n0aVar.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    @Override
    public final Iterator iterator() {
        n0a n0aVar = new n0a(this.a, this.b, (byte) 0);
        this.c.put(n0aVar, Boolean.FALSE);
        return n0aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            n0a n0aVar = (n0a) it;
            if (n0aVar.hasNext()) {
                sb.append(((Map.Entry) n0aVar.next()).toString());
                if (n0aVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
