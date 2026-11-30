package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class hde extends dce {
    public final transient ved s;
    public final transient Object[] w;
    public final transient int x;

    public hde(ved vedVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = vedVar;
        this.w = objArr;
        this.x = i;
    }

    public final hbe A() {
        return new bde(this);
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
        hbe hbeVar = this.n;
        if (hbeVar == null) {
            hbeVar = A();
            this.n = hbeVar;
        }
        return hbeVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        hbe hbeVar = this.n;
        if (hbeVar == null) {
            hbeVar = A();
            this.n = hbeVar;
        }
        return hbeVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
