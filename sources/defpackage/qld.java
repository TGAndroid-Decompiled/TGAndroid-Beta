package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class qld extends lid {
    public final transient ved h;
    public final transient Object[] n;
    public final transient boolean r;

    public qld(ved vedVar, Object[] objArr) {
        super((byte) 0);
        this.h = vedVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.h.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int h(Object[] objArr) {
        qhd qhdVar = this.f;
        if (qhdVar == null) {
            qhdVar = new lld(this);
            this.f = qhdVar;
        }
        return qhdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        qhd qhdVar = this.f;
        if (qhdVar == null) {
            qhdVar = new lld(this);
            this.f = qhdVar;
        }
        return qhdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
