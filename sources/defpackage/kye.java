package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class kye extends gxe {
    public final transient a0e s;
    public final transient Object[] w;
    public final transient int x;

    public kye(a0e a0eVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = a0eVar;
        this.w = objArr;
        this.x = i;
    }

    public final kwe A() {
        return new eye(this);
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
        kwe kweVar = this.n;
        if (kweVar == null) {
            kweVar = A();
            this.n = kweVar;
        }
        return kweVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        kwe kweVar = this.n;
        if (kweVar == null) {
            kweVar = A();
            this.n = kweVar;
        }
        return kweVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
