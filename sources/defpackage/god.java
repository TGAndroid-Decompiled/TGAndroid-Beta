package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class god extends mnd {
    public final transient and r;
    public final transient Object[] s;
    public final transient int w;

    public god(and andVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = andVar;
        this.s = objArr;
        this.w = i;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.r.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        mmd mmdVar = this.n;
        if (mmdVar == null) {
            mmdVar = new cod(this);
            this.n = mmdVar;
        }
        return mmdVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        mmd mmdVar = this.n;
        if (mmdVar == null) {
            mmdVar = new cod(this);
            this.n = mmdVar;
        }
        return mmdVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
