package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class cmd extends ild {
    public final transient vkd r;
    public final transient Object[] s;
    public final transient int w;

    public cmd(vkd vkdVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = vkdVar;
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
        hkd hkdVar = this.n;
        if (hkdVar == null) {
            hkdVar = new yld(this);
            this.n = hkdVar;
        }
        return hkdVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        hkd hkdVar = this.n;
        if (hkdVar == null) {
            hkdVar = new yld(this);
            this.n = hkdVar;
        }
        return hkdVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
