package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class crf extends anf {
    public final transient qhd h;
    public final transient Object[] n;
    public final transient boolean r;

    public crf(qhd qhdVar, Object[] objArr) {
        super((byte) 2);
        this.h = qhdVar;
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
        nhf nhfVar = this.f;
        if (nhfVar == null) {
            nhfVar = new qqf(this);
            this.f = nhfVar;
        }
        return nhfVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        nhf nhfVar = this.f;
        if (nhfVar == null) {
            nhfVar = new qqf(this);
            this.f = nhfVar;
        }
        return nhfVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
