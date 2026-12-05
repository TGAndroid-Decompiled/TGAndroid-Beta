package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class lld extends rkd {
    public final transient ekd r;
    public final transient Object[] s;
    public final transient int w;

    public lld(ekd ekdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = ekdVar;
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
        qjd qjdVar = this.n;
        if (qjdVar == null) {
            qjdVar = new hld(this);
            this.n = qjdVar;
        }
        return qjdVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        qjd qjdVar = this.n;
        if (qjdVar == null) {
            qjdVar = new hld(this);
            this.n = qjdVar;
        }
        return qjdVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
