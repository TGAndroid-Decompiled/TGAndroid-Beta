package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class bfe extends xde {
    public final transient ngd s;
    public final transient Object[] w;
    public final transient int x;

    public bfe(ngd ngdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = ngdVar;
        this.w = objArr;
        this.x = i;
    }

    public final bde A() {
        return new vee(this);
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
        bde bdeVar = this.n;
        if (bdeVar == null) {
            bdeVar = A();
            this.n = bdeVar;
        }
        return bdeVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        bde bdeVar = this.n;
        if (bdeVar == null) {
            bdeVar = A();
            this.n = bdeVar;
        }
        return bdeVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
