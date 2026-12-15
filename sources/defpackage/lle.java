package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class lle extends hke {
    public final transient ymd s;
    public final transient Object[] w;
    public final transient int x;

    public lle(ymd ymdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = ymdVar;
        this.w = objArr;
        this.x = i;
    }

    public final lje A() {
        return new fle(this);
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
        lje ljeVar = this.n;
        if (ljeVar == null) {
            ljeVar = A();
            this.n = ljeVar;
        }
        return ljeVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        lje ljeVar = this.n;
        if (ljeVar == null) {
            ljeVar = A();
            this.n = ljeVar;
        }
        return ljeVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
