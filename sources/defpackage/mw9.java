package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class mw9 implements Iterable {
    public jw9 a;
    public jw9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public jw9 c(Object obj) {
        jw9 jw9Var = this.a;
        while (jw9Var != null && !jw9Var.a.equals(obj)) {
            jw9Var = jw9Var.c;
        }
        return jw9Var;
    }

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mw9.equals(java.lang.Object):boolean");
    }

    public Object g(Object obj) {
        jw9 c = c(obj);
        if (c == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (lw9 lw9Var : weakHashMap.keySet()) {
                lw9Var.a(c);
            }
        }
        jw9 jw9Var = c.d;
        jw9 jw9Var2 = c.c;
        if (jw9Var != null) {
            jw9Var.c = jw9Var2;
        } else {
            this.a = jw9Var2;
        }
        jw9 jw9Var3 = c.c;
        if (jw9Var3 != null) {
            jw9Var3.d = jw9Var;
        } else {
            this.b = jw9Var;
        }
        c.c = null;
        c.d = null;
        return c.b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            iw9 iw9Var = (iw9) it;
            if (iw9Var.hasNext()) {
                i += ((Map.Entry) iw9Var.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    @Override
    public final Iterator iterator() {
        iw9 iw9Var = new iw9(this.a, this.b, (byte) 0);
        this.c.put(iw9Var, Boolean.FALSE);
        return iw9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            iw9 iw9Var = (iw9) it;
            if (iw9Var.hasNext()) {
                sb.append(((Map.Entry) iw9Var.next()).toString());
                if (iw9Var.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
