package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class g1e extends m0e {
    public final transient a0e r;
    public final transient Object[] s;
    public final transient int w;

    public g1e(a0e a0eVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = a0eVar;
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
        mzd mzdVar = this.n;
        if (mzdVar == null) {
            mzdVar = new c1e(this);
            this.n = mzdVar;
        }
        return mzdVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        mzd mzdVar = this.n;
        if (mzdVar == null) {
            mzdVar = new c1e(this);
            this.n = mzdVar;
        }
        return mzdVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
