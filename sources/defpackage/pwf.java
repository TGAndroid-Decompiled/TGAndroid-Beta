package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class pwf extends nsf {
    public final transient cnd h;
    public final transient Object[] n;
    public final transient boolean r;

    public pwf(cnd cndVar, Object[] objArr) {
        super((byte) 2);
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
        zmf zmfVar = this.f;
        if (zmfVar == null) {
            zmfVar = new dwf(this);
            this.f = zmfVar;
        }
        return zmfVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        zmf zmfVar = this.f;
        if (zmfVar == null) {
            zmfVar = new dwf(this);
            this.f = zmfVar;
        }
        return zmfVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
