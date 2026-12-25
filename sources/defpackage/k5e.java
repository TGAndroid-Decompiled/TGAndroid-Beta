package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class k5e extends g2e {
    public final transient ryd h;
    public final transient Object[] n;
    public final transient boolean r;

    public k5e(ryd rydVar, Object[] objArr) {
        super((byte) 0);
        this.h = rydVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        l1e l1eVar = this.f;
        if (l1eVar == null) {
            l1eVar = new f5e(this);
            this.f = l1eVar;
        }
        return l1eVar.c(objArr);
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
    public final Iterator iterator() {
        l1e l1eVar = this.f;
        if (l1eVar == null) {
            l1eVar = new f5e(this);
            this.f = l1eVar;
        }
        return l1eVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
