package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class eod extends knd {
    public final transient ymd r;
    public final transient Object[] s;
    public final transient int w;

    public eod(ymd ymdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = ymdVar;
        this.s = objArr;
        this.w = i;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.r.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        kmd kmdVar = this.n;
        if (kmdVar == null) {
            kmdVar = new aod(this);
            this.n = kmdVar;
        }
        return kmdVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        kmd kmdVar = this.n;
        if (kmdVar == null) {
            kmdVar = new aod(this);
            this.n = kmdVar;
        }
        return kmdVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
