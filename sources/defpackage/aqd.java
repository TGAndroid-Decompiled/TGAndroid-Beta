package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class aqd extends mnd {
    public final transient qhd h;
    public final transient Object[] n;
    public final transient boolean r;

    public aqd(qhd qhdVar, Object[] objArr) {
        super((byte) 1);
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
        ymd ymdVar = this.f;
        if (ymdVar == null) {
            ymdVar = new wpd(this);
            this.f = ymdVar;
        }
        return ymdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        ymd ymdVar = this.f;
        if (ymdVar == null) {
            ymdVar = new wpd(this);
            this.f = ymdVar;
        }
        return ymdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
