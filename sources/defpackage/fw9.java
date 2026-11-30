package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class fw9 implements Iterable {
    public cw9 a;
    public cw9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw9.equals(java.lang.Object):boolean");
    }

    public cw9 h(Object obj) {
        cw9 cw9Var = this.a;
        while (cw9Var != null && !cw9Var.a.equals(obj)) {
            cw9Var = cw9Var.c;
        }
        return cw9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            bw9 bw9Var = (bw9) it;
            if (bw9Var.hasNext()) {
                i += ((Map.Entry) bw9Var.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        cw9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (ew9 ew9Var : weakHashMap.keySet()) {
                ew9Var.a(h);
            }
        }
        cw9 cw9Var = h.d;
        cw9 cw9Var2 = h.c;
        if (cw9Var != null) {
            cw9Var.c = cw9Var2;
        } else {
            this.a = cw9Var2;
        }
        cw9 cw9Var3 = h.c;
        if (cw9Var3 != null) {
            cw9Var3.d = cw9Var;
        } else {
            this.b = cw9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        bw9 bw9Var = new bw9(this.a, this.b, (byte) 0);
        this.c.put(bw9Var, Boolean.FALSE);
        return bw9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            bw9 bw9Var = (bw9) it;
            if (bw9Var.hasNext()) {
                sb.append(((Map.Entry) bw9Var.next()).toString());
                if (bw9Var.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
