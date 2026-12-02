package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class dhe extends zfe {
    public final transient qid s;
    public final transient Object[] w;
    public final transient int x;

    public dhe(qid qidVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = qidVar;
        this.w = objArr;
        this.x = i;
    }

    public final dfe A() {
        return new xge(this);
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
        dfe dfeVar = this.n;
        if (dfeVar == null) {
            dfeVar = A();
            this.n = dfeVar;
        }
        return dfeVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        dfe dfeVar = this.n;
        if (dfeVar == null) {
            dfeVar = A();
            this.n = dfeVar;
        }
        return dfeVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.x;
    }
}
