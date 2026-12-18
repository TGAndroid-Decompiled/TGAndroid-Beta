package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class e4e extends b1e {
    public final transient mxd h;
    public final transient Object[] n;
    public final transient boolean r;

    public e4e(mxd mxdVar, Object[] objArr) {
        super((byte) 0);
        this.h = mxdVar;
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
    public final int f(Object[] objArr) {
        g0e g0eVar = this.f;
        if (g0eVar == null) {
            g0eVar = new z3e(this);
            this.f = g0eVar;
        }
        return g0eVar.f(objArr);
    }

    @Override
    public final Iterator iterator() {
        g0e g0eVar = this.f;
        if (g0eVar == null) {
            g0eVar = new z3e(this);
            this.f = g0eVar;
        }
        return g0eVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
