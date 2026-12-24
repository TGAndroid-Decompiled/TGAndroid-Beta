package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class qrd extends wqd {
    public final transient kqd r;
    public final transient Object[] s;
    public final transient int w;

    public qrd(kqd kqdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = kqdVar;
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
        wpd wpdVar = this.n;
        if (wpdVar == null) {
            wpdVar = new mrd(this);
            this.n = wpdVar;
        }
        return wpdVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        wpd wpdVar = this.n;
        if (wpdVar == null) {
            wpdVar = new mrd(this);
            this.n = wpdVar;
        }
        return wpdVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
