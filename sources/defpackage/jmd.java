package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class jmd extends pld {
    public final transient dld r;
    public final transient Object[] s;
    public final transient int w;

    public jmd(dld dldVar, Object[] objArr, int i) {
        super((byte) 2);
        this.r = dldVar;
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
        pkd pkdVar = this.n;
        if (pkdVar == null) {
            pkdVar = new fmd(this);
            this.n = pkdVar;
        }
        return pkdVar.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        pkd pkdVar = this.n;
        if (pkdVar == null) {
            pkdVar = new fmd(this);
            this.n = pkdVar;
        }
        return pkdVar.p(objArr);
    }

    @Override
    public final int size() {
        return this.w;
    }
}
