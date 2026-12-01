package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class bqd extends nnd {
    public final transient rhd h;
    public final transient Object[] n;
    public final transient boolean r;

    public bqd(rhd rhdVar, Object[] objArr) {
        super((byte) 1);
        this.h = rhdVar;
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
        zmd zmdVar = this.f;
        if (zmdVar == null) {
            zmdVar = new xpd(this);
            this.f = zmdVar;
        }
        return zmdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        zmd zmdVar = this.f;
        if (zmdVar == null) {
            zmdVar = new xpd(this);
            this.f = zmdVar;
        }
        return zmdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
