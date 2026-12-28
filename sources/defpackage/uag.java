package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class uag extends aag {
    public final transient o9g r;
    public final transient Object[] s;
    public final transient int w;

    public uag(o9g o9gVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = o9gVar;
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
        a9g a9gVar = this.n;
        if (a9gVar == null) {
            a9gVar = new qag(this);
            this.n = a9gVar;
        }
        return a9gVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        a9g a9gVar = this.n;
        if (a9gVar == null) {
            a9gVar = new qag(this);
            this.n = a9gVar;
        }
        return a9gVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
