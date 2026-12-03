package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class che extends yfe {
    public final transient pid s;
    public final transient Object[] w;
    public final transient int x;

    public che(pid pidVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = pidVar;
        this.w = objArr;
        this.x = i;
    }

    public final cfe A() {
        return new wge(this);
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
        cfe cfeVar = this.n;
        if (cfeVar == null) {
            cfeVar = A();
            this.n = cfeVar;
        }
        return cfeVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        cfe cfeVar = this.n;
        if (cfeVar == null) {
            cfeVar = A();
            this.n = cfeVar;
        }
        return cfeVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
