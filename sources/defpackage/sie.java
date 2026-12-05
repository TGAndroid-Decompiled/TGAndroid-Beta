package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class sie extends ohe {
    public final transient ekd s;
    public final transient Object[] w;
    public final transient int x;

    public sie(ekd ekdVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = ekdVar;
        this.w = objArr;
        this.x = i;
    }

    public final sge A() {
        return new mie(this);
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
        sge sgeVar = this.n;
        if (sgeVar == null) {
            sgeVar = A();
            this.n = sgeVar;
        }
        return sgeVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        sge sgeVar = this.n;
        if (sgeVar == null) {
            sgeVar = A();
            this.n = sgeVar;
        }
        return sgeVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
