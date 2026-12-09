package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class quf extends oqf {
    public final transient dld h;
    public final transient Object[] n;
    public final transient boolean r;

    public quf(dld dldVar, Object[] objArr) {
        super((byte) 2);
        this.h = dldVar;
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
        blf blfVar = this.f;
        if (blfVar == null) {
            blfVar = new euf(this);
            this.f = blfVar;
        }
        return blfVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        blf blfVar = this.f;
        if (blfVar == null) {
            blfVar = new euf(this);
            this.f = blfVar;
        }
        return blfVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
