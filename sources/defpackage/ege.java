package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class ege extends afe {
    public final transient rhd s;
    public final transient Object[] w;
    public final transient int x;

    public ege(rhd rhdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = rhdVar;
        this.w = objArr;
        this.x = i;
    }

    public final eee A() {
        return new yfe(this);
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
        eee eeeVar = this.n;
        if (eeeVar == null) {
            eeeVar = A();
            this.n = eeeVar;
        }
        return eeeVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        eee eeeVar = this.n;
        if (eeeVar == null) {
            eeeVar = A();
            this.n = eeeVar;
        }
        return eeeVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
