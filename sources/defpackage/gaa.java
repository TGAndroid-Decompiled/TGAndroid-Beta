package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class gaa implements Iterable {
    public daa a;
    public daa b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public daa c(Object obj) {
        daa daaVar = this.a;
        while (daaVar != null && !daaVar.a.equals(obj)) {
            daaVar = daaVar.c;
        }
        return daaVar;
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gaa.equals(java.lang.Object):boolean");
    }

    public Object g(Object obj) {
        daa c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (faa faaVar : weakHashMap.keySet()) {
                faaVar.a(c);
            }
        }
        daa daaVar = c.d;
        daa daaVar2 = c.c;
        if (daaVar != null) {
            daaVar.c = daaVar2;
        } else {
            this.a = daaVar2;
        }
        daa daaVar3 = c.c;
        if (daaVar3 != null) {
            daaVar3.d = daaVar;
        } else {
            this.b = daaVar;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            caa caaVar = (caa) it;
            if (caaVar.hasNext()) {
                i += ((Map.Entry) caaVar.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    @Override
    public final Iterator iterator() {
        caa caaVar = new caa(this.a, this.b, (byte) 0);
        this.c.put(caaVar, Boolean.FALSE);
        return caaVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            caa caaVar = (caa) it;
            if (caaVar.hasNext()) {
                sb.append(((Map.Entry) caaVar.next()).toString());
                if (caaVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
