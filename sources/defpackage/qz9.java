package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
public class qz9 implements Iterable {
    public nz9 a;
    public nz9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public final boolean equals(java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz9.equals(java.lang.Object):boolean");
    }

    public nz9 h(Object obj) {
        nz9 nz9Var = this.a;
        while (nz9Var != null && !nz9Var.a.equals(obj)) {
            nz9Var = nz9Var.c;
        }
        return nz9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            mz9 mz9Var = (mz9) it;
            if (mz9Var.hasNext()) {
                i += ((Map.Entry) mz9Var.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    public Object i(Object obj) {
        nz9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            for (pz9 pz9Var : weakHashMap.keySet()) {
                pz9Var.a(h);
            }
        }
        nz9 nz9Var = h.d;
        nz9 nz9Var2 = h.c;
        if (nz9Var != null) {
            nz9Var.c = nz9Var2;
        } else {
            this.a = nz9Var2;
        }
        nz9 nz9Var3 = h.c;
        if (nz9Var3 != null) {
            nz9Var3.d = nz9Var;
        } else {
            this.b = nz9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override
    public final Iterator iterator() {
        mz9 mz9Var = new mz9(this.a, this.b, (byte) 0);
        this.c.put(mz9Var, Boolean.FALSE);
        return mz9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            mz9 mz9Var = (mz9) it;
            if (mz9Var.hasNext()) {
                sb.append(((Map.Entry) mz9Var.next()).toString());
                if (mz9Var.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
