package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class age extends wee {
    public final transient nhd s;
    public final transient Object[] w;
    public final transient int x;

    public age(nhd nhdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = nhdVar;
        this.w = objArr;
        this.x = i;
    }

    public final aee A() {
        return new ufe(this);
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
        aee aeeVar = this.n;
        if (aeeVar == null) {
            aeeVar = A();
            this.n = aeeVar;
        }
        return aeeVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        aee aeeVar = this.n;
        if (aeeVar == null) {
            aeeVar = A();
            this.n = aeeVar;
        }
        return aeeVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
