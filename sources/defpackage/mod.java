package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class mod extends gld {
    public final transient qhd h;
    public final transient Object[] n;
    public final transient boolean r;

    public mod(qhd qhdVar, Object[] objArr) {
        super((byte) 0);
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
        lkd lkdVar = this.f;
        if (lkdVar == null) {
            lkdVar = new hod(this);
            this.f = lkdVar;
        }
        return lkdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        lkd lkdVar = this.f;
        if (lkdVar == null) {
            lkdVar = new hod(this);
            this.f = lkdVar;
        }
        return lkdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
