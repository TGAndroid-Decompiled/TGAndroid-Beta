package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class bgd extends hfd {
    public final transient ved r;
    public final transient Object[] s;
    public final transient int w;

    public bgd(ved vedVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = vedVar;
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
        hed hedVar = this.n;
        if (hedVar == null) {
            hedVar = new xfd(this);
            this.n = hedVar;
        }
        return hedVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        hed hedVar = this.n;
        if (hedVar == null) {
            hedVar = new xfd(this);
            this.n = hedVar;
        }
        return hedVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
