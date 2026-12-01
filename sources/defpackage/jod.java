package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class jod extends dld {
    public final transient nhd h;
    public final transient Object[] n;
    public final transient boolean r;

    public jod(nhd nhdVar, Object[] objArr) {
        super((byte) 0);
        this.h = nhdVar;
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
        ikd ikdVar = this.f;
        if (ikdVar == null) {
            ikdVar = new eod(this);
            this.f = ikdVar;
        }
        return ikdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        ikd ikdVar = this.f;
        if (ikdVar == null) {
            ikdVar = new eod(this);
            this.f = ikdVar;
        }
        return ikdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
