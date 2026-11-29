package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class uof extends skf {
    public final transient hfd h;
    public final transient Object[] n;
    public final transient boolean r;

    public uof(hfd hfdVar, Object[] objArr) {
        super((byte) 2);
        this.h = hfdVar;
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
        fff fffVar = this.f;
        if (fffVar == null) {
            fffVar = new iof(this);
            this.f = fffVar;
        }
        return fffVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        fff fffVar = this.f;
        if (fffVar == null) {
            fffVar = new iof(this);
            this.f = fffVar;
        }
        return fffVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
