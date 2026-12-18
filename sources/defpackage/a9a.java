package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class a9a implements Iterable {
    public x8a a;
    public x8a b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a9a.equals(java.lang.Object):boolean");
    }

    public x8a f(Object obj) {
        x8a x8aVar = this.a;
        while (x8aVar != null && !x8aVar.a.equals(obj)) {
            x8aVar = x8aVar.c;
        }
        return x8aVar;
    }

    public Object g(Object obj) {
        x8a f = f(obj);
        if (f == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (z8a z8aVar : weakHashMap.keySet()) {
                z8aVar.a(f);
            }
        }
        x8a x8aVar = f.d;
        x8a x8aVar2 = f.c;
        if (x8aVar != null) {
            x8aVar.c = x8aVar2;
        } else {
            this.a = x8aVar2;
        }
        x8a x8aVar3 = f.c;
        if (x8aVar3 != null) {
            x8aVar3.d = x8aVar;
        } else {
            this.b = x8aVar;
        }
        f.c = null;
        f.d = null;
        return f.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            w8a w8aVar = (w8a) it;
            if (w8aVar.hasNext()) {
                i += ((Map.Entry) w8aVar.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    @Override
    public final Iterator iterator() {
        w8a w8aVar = new w8a(this.a, this.b, (byte) 0);
        this.c.put(w8aVar, Boolean.FALSE);
        return w8aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            w8a w8aVar = (w8a) it;
            if (w8aVar.hasNext()) {
                sb.append(((Map.Entry) w8aVar.next()).toString());
                if (w8aVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
