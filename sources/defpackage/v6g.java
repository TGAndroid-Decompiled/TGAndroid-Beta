package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class v6g extends t2g {
    public final transient mxd h;
    public final transient Object[] n;
    public final transient boolean r;

    public v6g(mxd mxdVar, Object[] objArr) {
        super((byte) 2);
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
        fxf fxfVar = this.f;
        if (fxfVar == null) {
            fxfVar = new j6g(this);
            this.f = fxfVar;
        }
        return fxfVar.f(objArr);
    }

    @Override
    public final Iterator iterator() {
        fxf fxfVar = this.f;
        if (fxfVar == null) {
            fxfVar = new j6g(this);
            this.f = fxfVar;
        }
        return fxfVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
