package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class brd extends nod {
    public final transient qid h;
    public final transient Object[] n;
    public final transient boolean r;

    public brd(qid qidVar, Object[] objArr) {
        super((byte) 1);
        this.h = qidVar;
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
        znd zndVar = this.f;
        if (zndVar == null) {
            zndVar = new xqd(this);
            this.f = zndVar;
        }
        return zndVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        znd zndVar = this.f;
        if (zndVar == null) {
            zndVar = new xqd(this);
            this.f = zndVar;
        }
        return zndVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
