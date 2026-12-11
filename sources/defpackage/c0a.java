package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class c0a implements Iterable {
    public zz9 a;
    public zz9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c0a.equals(java.lang.Object):boolean");
    }

    public zz9 h(Object obj) {
        zz9 zz9Var = this.a;
        while (zz9Var != null && !zz9Var.a.equals(obj)) {
            zz9Var = zz9Var.c;
        }
        return zz9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            yz9 yz9Var = (yz9) it;
            if (yz9Var.hasNext()) {
                i += ((Map.Entry) yz9Var.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        zz9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (b0a b0aVar : weakHashMap.keySet()) {
                b0aVar.a(h);
            }
        }
        zz9 zz9Var = h.d;
        zz9 zz9Var2 = h.c;
        if (zz9Var != null) {
            zz9Var.c = zz9Var2;
        } else {
            this.a = zz9Var2;
        }
        zz9 zz9Var3 = h.c;
        if (zz9Var3 != null) {
            zz9Var3.d = zz9Var;
        } else {
            this.b = zz9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        yz9 yz9Var = new yz9(this.a, this.b, (byte) 0);
        this.c.put(yz9Var, Boolean.FALSE);
        return yz9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            yz9 yz9Var = (yz9) it;
            if (yz9Var.hasNext()) {
                sb.append(((Map.Entry) yz9Var.next()).toString());
                if (yz9Var.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
