package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class ngd extends tfd {
    public final transient hfd r;
    public final transient Object[] s;
    public final transient int w;

    public ngd(hfd hfdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = hfdVar;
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
        ted tedVar = this.n;
        if (tedVar == null) {
            tedVar = new jgd(this);
            this.n = tedVar;
        }
        return tedVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        ted tedVar = this.n;
        if (tedVar == null) {
            tedVar = new jgd(this);
            this.n = tedVar;
        }
        return tedVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
