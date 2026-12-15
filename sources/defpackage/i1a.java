package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class i1a implements Iterable {
    public f1a a;
    public f1a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i1a.equals(java.lang.Object):boolean");
    }

    public f1a h(Object obj) {
        f1a f1aVar = this.a;
        while (f1aVar != null && !f1aVar.a.equals(obj)) {
            f1aVar = f1aVar.c;
        }
        return f1aVar;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            e1a e1aVar = (e1a) it;
            if (e1aVar.hasNext()) {
                i += ((Map.Entry) e1aVar.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        f1a h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (h1a h1aVar : weakHashMap.keySet()) {
                h1aVar.a(h);
            }
        }
        f1a f1aVar = h.d;
        f1a f1aVar2 = h.c;
        if (f1aVar != null) {
            f1aVar.c = f1aVar2;
        } else {
            this.a = f1aVar2;
        }
        f1a f1aVar3 = h.c;
        if (f1aVar3 != null) {
            f1aVar3.d = f1aVar;
        } else {
            this.b = f1aVar;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        e1a e1aVar = new e1a(this.a, this.b, (byte) 0);
        this.c.put(e1aVar, Boolean.FALSE);
        return e1aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            e1a e1aVar = (e1a) it;
            if (e1aVar.hasNext()) {
                sb.append(((Map.Entry) e1aVar.next()).toString());
                if (e1aVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
