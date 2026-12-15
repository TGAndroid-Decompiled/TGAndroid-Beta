package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class nle extends jke {
    public final transient and s;
    public final transient Object[] w;
    public final transient int x;

    public nle(and andVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = andVar;
        this.w = objArr;
        this.x = i;
    }

    public final nje A() {
        return new hle(this);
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
        nje njeVar = this.n;
        if (njeVar == null) {
            njeVar = A();
            this.n = njeVar;
        }
        return njeVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        nje njeVar = this.n;
        if (njeVar == null) {
            njeVar = A();
            this.n = njeVar;
        }
        return njeVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
