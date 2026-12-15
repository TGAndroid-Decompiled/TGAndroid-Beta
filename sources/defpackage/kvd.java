package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class kvd extends wsd {
    public final transient and h;
    public final transient Object[] n;
    public final transient boolean r;

    public kvd(and andVar, Object[] objArr) {
        super((byte) 1);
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
        jsd jsdVar = this.f;
        if (jsdVar == null) {
            jsdVar = new gvd(this);
            this.f = jsdVar;
        }
        return jsdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        jsd jsdVar = this.f;
        if (jsdVar == null) {
            jsdVar = new gvd(this);
            this.f = jsdVar;
        }
        return jsdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
