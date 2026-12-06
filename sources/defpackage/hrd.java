package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class hrd extends bod {
    public final transient kkd h;
    public final transient Object[] n;
    public final transient boolean r;

    public hrd(kkd kkdVar, Object[] objArr) {
        super((byte) 0);
        this.h = kkdVar;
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
        gnd gndVar = this.f;
        if (gndVar == null) {
            gndVar = new brd(this);
            this.f = gndVar;
        }
        return gndVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        gnd gndVar = this.f;
        if (gndVar == null) {
            gndVar = new brd(this);
            this.f = gndVar;
        }
        return gndVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
