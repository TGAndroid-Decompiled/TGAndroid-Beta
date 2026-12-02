package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class npd extends hmd {
    public final transient qid h;
    public final transient Object[] n;
    public final transient boolean r;

    public npd(qid qidVar, Object[] objArr) {
        super((byte) 0);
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
        mld mldVar = this.f;
        if (mldVar == null) {
            mldVar = new ipd(this);
            this.f = mldVar;
        }
        return mldVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        mld mldVar = this.f;
        if (mldVar == null) {
            mldVar = new ipd(this);
            this.f = mldVar;
        }
        return mldVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
