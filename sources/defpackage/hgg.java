package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class hgg extends edg {
    public final transient o9g h;
    public final transient Object[] n;
    public final transient boolean r;

    public hgg(o9g o9gVar, Object[] objArr) {
        super((byte) 0);
        this.h = o9gVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        jcg jcgVar = this.f;
        if (jcgVar == null) {
            jcgVar = new cgg(this);
            this.f = jcgVar;
        }
        return jcgVar.c(objArr);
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
    public final Iterator iterator() {
        jcg jcgVar = this.f;
        if (jcgVar == null) {
            jcgVar = new cgg(this);
            this.f = jcgVar;
        }
        return jcgVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
