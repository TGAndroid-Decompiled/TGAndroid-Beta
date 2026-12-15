package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class mvd extends ysd {
    public final transient cnd h;
    public final transient Object[] n;
    public final transient boolean r;

    public mvd(cnd cndVar, Object[] objArr) {
        super((byte) 1);
        this.h = cndVar;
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
        lsd lsdVar = this.f;
        if (lsdVar == null) {
            lsdVar = new ivd(this);
            this.f = lsdVar;
        }
        return lsdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        lsd lsdVar = this.f;
        if (lsdVar == null) {
            lsdVar = new ivd(this);
            this.f = lsdVar;
        }
        return lsdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
