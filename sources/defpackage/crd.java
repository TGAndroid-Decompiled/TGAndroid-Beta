package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class crd extends wnd {
    public final transient ekd h;
    public final transient Object[] n;
    public final transient boolean r;

    public crd(ekd ekdVar, Object[] objArr) {
        super((byte) 0);
        this.h = ekdVar;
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
        bnd bndVar = this.f;
        if (bndVar == null) {
            bndVar = new xqd(this);
            this.f = bndVar;
        }
        return bndVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        bnd bndVar = this.f;
        if (bndVar == null) {
            bndVar = new xqd(this);
            this.f = bndVar;
        }
        return bndVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
