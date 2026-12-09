package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class ntd extends zqd {
    public final transient dld h;
    public final transient Object[] n;
    public final transient boolean r;

    public ntd(dld dldVar, Object[] objArr) {
        super((byte) 1);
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
        mqd mqdVar = this.f;
        if (mqdVar == null) {
            mqdVar = new jtd(this);
            this.f = mqdVar;
        }
        return mqdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        mqd mqdVar = this.f;
        if (mqdVar == null) {
            mqdVar = new jtd(this);
            this.f = mqdVar;
        }
        return mqdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
