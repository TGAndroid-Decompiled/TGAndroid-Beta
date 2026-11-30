package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class aqf extends ylf {
    public final transient ngd h;
    public final transient Object[] n;
    public final transient boolean r;

    public aqf(ngd ngdVar, Object[] objArr) {
        super((byte) 2);
        this.h = ngdVar;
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
        lgf lgfVar = this.f;
        if (lgfVar == null) {
            lgfVar = new opf(this);
            this.f = lgfVar;
        }
        return lgfVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        lgf lgfVar = this.f;
        if (lgfVar == null) {
            lgfVar = new opf(this);
            this.f = lgfVar;
        }
        return lgfVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
