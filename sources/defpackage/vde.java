package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class vde extends rce {
    public final transient hfd s;
    public final transient Object[] w;
    public final transient int x;

    public vde(hfd hfdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = hfdVar;
        this.w = objArr;
        this.x = i;
    }

    public final vbe A() {
        return new pde(this);
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.s.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        vbe vbeVar = this.n;
        if (vbeVar == null) {
            vbeVar = A();
            this.n = vbeVar;
        }
        return vbeVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        vbe vbeVar = this.n;
        if (vbeVar == null) {
            vbeVar = A();
            this.n = vbeVar;
        }
        return vbeVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
