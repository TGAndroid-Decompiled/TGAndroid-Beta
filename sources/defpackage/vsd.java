package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class vsd extends gqd {
    public final transient kkd h;
    public final transient Object[] n;
    public final transient boolean r;

    public vsd(kkd kkdVar, Object[] objArr) {
        super((byte) 1);
        this.h = kkdVar;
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
        tpd tpdVar = this.f;
        if (tpdVar == null) {
            tpdVar = new rsd(this);
            this.f = tpdVar;
        }
        return tpdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        tpd tpdVar = this.f;
        if (tpdVar == null) {
            tpdVar = new rsd(this);
            this.f = tpdVar;
        }
        return tpdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
