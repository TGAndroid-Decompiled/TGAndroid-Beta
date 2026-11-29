package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class cmd extends xid {
    public final transient hfd h;
    public final transient Object[] n;
    public final transient boolean r;

    public cmd(hfd hfdVar, Object[] objArr) {
        super((byte) 0);
        this.h = hfdVar;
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
        cid cidVar = this.f;
        if (cidVar == null) {
            cidVar = new xld(this);
            this.f = cidVar;
        }
        return cidVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        cid cidVar = this.f;
        if (cidVar == null) {
            cidVar = new xld(this);
            this.f = cidVar;
        }
        return cidVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
