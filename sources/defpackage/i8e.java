package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class i8e extends t5e {
    public final transient a0e h;
    public final transient Object[] n;
    public final transient boolean r;

    public i8e(a0e a0eVar, Object[] objArr) {
        super((byte) 1);
        this.h = a0eVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        e5e e5eVar = this.f;
        if (e5eVar == null) {
            e5eVar = new d8e(this);
            this.f = e5eVar;
        }
        return e5eVar.c(objArr);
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
        e5e e5eVar = this.f;
        if (e5eVar == null) {
            e5eVar = new d8e(this);
            this.f = e5eVar;
        }
        return e5eVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
