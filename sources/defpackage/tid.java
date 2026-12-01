package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class tid extends zhd {
    public final transient nhd r;
    public final transient Object[] s;
    public final transient int w;

    public tid(nhd nhdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = nhdVar;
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
        zgd zgdVar = this.n;
        if (zgdVar == null) {
            zgdVar = new pid(this);
            this.n = zgdVar;
        }
        return zgdVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        zgd zgdVar = this.n;
        if (zgdVar == null) {
            zgdVar = new pid(this);
            this.n = zgdVar;
        }
        return zgdVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
