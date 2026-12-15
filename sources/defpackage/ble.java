package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class ble extends xje {
    public final transient pmd s;
    public final transient Object[] w;
    public final transient int x;

    public ble(pmd pmdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = pmdVar;
        this.w = objArr;
        this.x = i;
    }

    public final bje A() {
        return new vke(this);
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
        bje bjeVar = this.n;
        if (bjeVar == null) {
            bjeVar = A();
            this.n = bjeVar;
        }
        return bjeVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        bje bjeVar = this.n;
        if (bjeVar == null) {
            bjeVar = A();
            this.n = bjeVar;
        }
        return bjeVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
