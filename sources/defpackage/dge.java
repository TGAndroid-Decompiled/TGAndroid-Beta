package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class dge extends zee {
    public final transient qhd s;
    public final transient Object[] w;
    public final transient int x;

    public dge(qhd qhdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = qhdVar;
        this.w = objArr;
        this.x = i;
    }

    public final dee A() {
        return new xfe(this);
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.s.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        dee deeVar = this.n;
        if (deeVar == null) {
            deeVar = A();
            this.n = deeVar;
        }
        return deeVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        dee deeVar = this.n;
        if (deeVar == null) {
            deeVar = A();
            this.n = deeVar;
        }
        return deeVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
