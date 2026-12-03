package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class vjd extends bjd {
    public final transient pid r;
    public final transient Object[] s;
    public final transient int w;

    public vjd(pid pidVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = pidVar;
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
        bid bidVar = this.n;
        if (bidVar == null) {
            bidVar = new rjd(this);
            this.n = bidVar;
        }
        return bidVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        bid bidVar = this.n;
        if (bidVar == null) {
            bidVar = new rjd(this);
            this.n = bidVar;
        }
        return bidVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
