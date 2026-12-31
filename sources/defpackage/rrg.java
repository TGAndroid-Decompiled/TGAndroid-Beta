package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class rrg extends nog {
    public final transient xkg h;
    public final transient Object[] n;
    public final transient boolean r;

    public rrg(xkg xkgVar, Object[] objArr) {
        super((byte) 0);
        this.h = xkgVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        sng sngVar = this.f;
        if (sngVar == null) {
            sngVar = new mrg(this);
            this.f = sngVar;
        }
        return sngVar.c(objArr);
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
        sng sngVar = this.f;
        if (sngVar == null) {
            sngVar = new mrg(this);
            this.f = sngVar;
        }
        return sngVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
