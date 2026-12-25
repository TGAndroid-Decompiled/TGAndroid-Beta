package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class bxe extends xve {
    public final transient ryd s;
    public final transient Object[] w;
    public final transient int x;

    public bxe(ryd rydVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = rydVar;
        this.w = objArr;
        this.x = i;
    }

    public final bve A() {
        return new vwe(this);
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
        bve bveVar = this.n;
        if (bveVar == null) {
            bveVar = A();
            this.n = bveVar;
        }
        return bveVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        bve bveVar = this.n;
        if (bveVar == null) {
            bveVar = A();
            this.n = bveVar;
        }
        return bveVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
