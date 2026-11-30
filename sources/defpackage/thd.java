package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class thd extends zgd {
    public final transient ngd r;
    public final transient Object[] s;
    public final transient int w;

    public thd(ngd ngdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = ngdVar;
        this.s = objArr;
        this.w = i;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.r.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        zfd zfdVar = this.n;
        if (zfdVar == null) {
            zfdVar = new phd(this);
            this.n = zfdVar;
        }
        return zfdVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        zfd zfdVar = this.n;
        if (zfdVar == null) {
            zfdVar = new phd(this);
            this.n = zfdVar;
        }
        return zfdVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
