package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class lwf extends jsf {
    public final transient ymd h;
    public final transient Object[] n;
    public final transient boolean r;

    public lwf(ymd ymdVar, Object[] objArr) {
        super((byte) 2);
        this.h = ymdVar;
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
        vmf vmfVar = this.f;
        if (vmfVar == null) {
            vmfVar = new zvf(this);
            this.f = vmfVar;
        }
        return vmfVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        vmf vmfVar = this.f;
        if (vmfVar == null) {
            vmfVar = new zvf(this);
            this.f = vmfVar;
        }
        return vmfVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
