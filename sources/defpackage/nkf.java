package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class nkf extends tjf {
    public final transient hjf r;
    public final transient Object[] s;
    public final transient int w;

    public nkf(hjf hjfVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = hjfVar;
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
        tif tifVar = this.n;
        if (tifVar == null) {
            tifVar = new jkf(this);
            this.n = tifVar;
        }
        return tifVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        tif tifVar = this.n;
        if (tifVar == null) {
            tifVar = new jkf(this);
            this.n = tifVar;
        }
        return tifVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
