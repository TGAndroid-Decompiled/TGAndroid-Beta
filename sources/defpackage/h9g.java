package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class h9g extends f5g {
    public final transient a0e h;
    public final transient Object[] n;
    public final transient boolean r;

    public h9g(a0e a0eVar, Object[] objArr) {
        super((byte) 2);
        this.h = a0eVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        szf szfVar = this.f;
        if (szfVar == null) {
            szfVar = new v8g(this);
            this.f = szfVar;
        }
        return szfVar.c(objArr);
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
        szf szfVar = this.f;
        if (szfVar == null) {
            szfVar = new v8g(this);
            this.f = szfVar;
        }
        return szfVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
