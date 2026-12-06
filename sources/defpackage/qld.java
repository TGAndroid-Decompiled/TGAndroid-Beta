package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class qld extends wkd {
    public final transient kkd r;
    public final transient Object[] s;
    public final transient int w;

    public qld(kkd kkdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = kkdVar;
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
        wjd wjdVar = this.n;
        if (wjdVar == null) {
            wjdVar = new mld(this);
            this.n = wjdVar;
        }
        return wjdVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        wjd wjdVar = this.n;
        if (wjdVar == null) {
            wjdVar = new mld(this);
            this.n = wjdVar;
        }
        return wjdVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
