package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class htd extends sqd {
    public final transient vkd h;
    public final transient Object[] n;
    public final transient boolean r;

    public htd(vkd vkdVar, Object[] objArr) {
        super((byte) 1);
        this.h = vkdVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.h.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int h(Object[] objArr) {
        fqd fqdVar = this.f;
        if (fqdVar == null) {
            fqdVar = new dtd(this);
            this.f = fqdVar;
        }
        return fqdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        fqd fqdVar = this.f;
        if (fqdVar == null) {
            fqdVar = new dtd(this);
            this.f = fqdVar;
        }
        return fqdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
