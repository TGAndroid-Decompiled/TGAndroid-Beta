package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class o9a implements Iterable {
    public l9a a;
    public l9a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public l9a c(Object obj) {
        l9a l9aVar = this.a;
        while (l9aVar != null && !l9aVar.a.equals(obj)) {
            l9aVar = l9aVar.c;
        }
        return l9aVar;
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o9a.equals(java.lang.Object):boolean");
    }

    public Object g(Object obj) {
        l9a c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (n9a n9aVar : weakHashMap.keySet()) {
                n9aVar.a(c);
            }
        }
        l9a l9aVar = c.d;
        l9a l9aVar2 = c.c;
        if (l9aVar != null) {
            l9aVar.c = l9aVar2;
        } else {
            this.a = l9aVar2;
        }
        l9a l9aVar3 = c.c;
        if (l9aVar3 != null) {
            l9aVar3.d = l9aVar;
        } else {
            this.b = l9aVar;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            k9a k9aVar = (k9a) it;
            if (k9aVar.hasNext()) {
                i += ((Map.Entry) k9aVar.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    @Override
    public final Iterator iterator() {
        k9a k9aVar = new k9a(this.a, this.b, (byte) 0);
        this.c.put(k9aVar, Boolean.FALSE);
        return k9aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            k9a k9aVar = (k9a) it;
            if (k9aVar.hasNext()) {
                sb.append(((Map.Entry) k9aVar.next()).toString());
                if (k9aVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
