package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class ple extends lke {
    public final transient cnd s;
    public final transient Object[] w;
    public final transient int x;

    public ple(cnd cndVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = cndVar;
        this.w = objArr;
        this.x = i;
    }

    public final pje A() {
        return new jle(this);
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
        pje pjeVar = this.n;
        if (pjeVar == null) {
            pjeVar = A();
            this.n = pjeVar;
        }
        return pjeVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        pje pjeVar = this.n;
        if (pjeVar == null) {
            pjeVar = A();
            this.n = pjeVar;
        }
        return pjeVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
