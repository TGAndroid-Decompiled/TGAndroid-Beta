package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class nwf extends lsf {
    public final transient and h;
    public final transient Object[] n;
    public final transient boolean r;

    public nwf(and andVar, Object[] objArr) {
        super((byte) 2);
        this.h = andVar;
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
        xmf xmfVar = this.f;
        if (xmfVar == null) {
            xmfVar = new bwf(this);
            this.f = xmfVar;
        }
        return xmfVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        xmf xmfVar = this.f;
        if (xmfVar == null) {
            xmfVar = new bwf(this);
            this.f = xmfVar;
        }
        return xmfVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
