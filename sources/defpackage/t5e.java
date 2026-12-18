package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class t5e extends e3e {
    public final transient mxd h;
    public final transient Object[] n;
    public final transient boolean r;

    public t5e(mxd mxdVar, Object[] objArr) {
        super((byte) 1);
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
        q2e q2eVar = this.f;
        if (q2eVar == null) {
            q2eVar = new o5e(this);
            this.f = q2eVar;
        }
        return q2eVar.f(objArr);
    }

    @Override
    public final Iterator iterator() {
        q2e q2eVar = this.f;
        if (q2eVar == null) {
            q2eVar = new o5e(this);
            this.f = q2eVar;
        }
        return q2eVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
