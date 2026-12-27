package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class osh extends loh {
    public final transient hjf h;
    public final transient Object[] n;
    public final transient boolean r;

    public osh(hjf hjfVar, Object[] objArr) {
        super((byte) 2);
        this.h = hjfVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        yih yihVar = this.f;
        if (yihVar == null) {
            yihVar = new csh(this);
            this.f = yihVar;
        }
        return yihVar.c(objArr);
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
        yih yihVar = this.f;
        if (yihVar == null) {
            yihVar = new csh(this);
            this.f = yihVar;
        }
        return yihVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
