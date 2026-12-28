package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class vii extends tei {
    public final transient o9g h;
    public final transient Object[] n;
    public final transient boolean r;

    public vii(o9g o9gVar, Object[] objArr) {
        super((byte) 2);
        this.h = o9gVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        g9i g9iVar = this.f;
        if (g9iVar == null) {
            g9iVar = new jii(this);
            this.f = g9iVar;
        }
        return g9iVar.c(objArr);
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
        g9i g9iVar = this.f;
        if (g9iVar == null) {
            g9iVar = new jii(this);
            this.f = g9iVar;
        }
        return g9iVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
