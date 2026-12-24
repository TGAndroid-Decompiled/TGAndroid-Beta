package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class oaa implements Iterable {
    public laa a;
    public laa b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public laa c(Object obj) {
        laa laaVar = this.a;
        while (laaVar != null && !laaVar.a.equals(obj)) {
            laaVar = laaVar.c;
        }
        return laaVar;
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oaa.equals(java.lang.Object):boolean");
    }

    public Object g(Object obj) {
        laa c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (naa naaVar : weakHashMap.keySet()) {
                naaVar.a(c);
            }
        }
        laa laaVar = c.d;
        laa laaVar2 = c.c;
        if (laaVar != null) {
            laaVar.c = laaVar2;
        } else {
            this.a = laaVar2;
        }
        laa laaVar3 = c.c;
        if (laaVar3 != null) {
            laaVar3.d = laaVar;
        } else {
            this.b = laaVar;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            kaa kaaVar = (kaa) it;
            if (kaaVar.hasNext()) {
                i += ((Map.Entry) kaaVar.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    @Override
    public final Iterator iterator() {
        kaa kaaVar = new kaa(this.a, this.b, (byte) 0);
        this.c.put(kaaVar, Boolean.FALSE);
        return kaaVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            kaa kaaVar = (kaa) it;
            if (kaaVar.hasNext()) {
                sb.append(((Map.Entry) kaaVar.next()).toString());
                if (kaaVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
