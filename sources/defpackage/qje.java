package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class qje extends mie {
    public final transient dld s;
    public final transient Object[] w;
    public final transient int x;

    public qje(dld dldVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = dldVar;
        this.w = objArr;
        this.x = i;
    }

    public final qhe A() {
        return new kje(this);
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
        qhe qheVar = this.n;
        if (qheVar == null) {
            qheVar = A();
            this.n = qheVar;
        }
        return qheVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        qhe qheVar = this.n;
        if (qheVar == null) {
            qheVar = A();
            this.n = qheVar;
        }
        return qheVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
