package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class rlg extends ajg {
    public final transient idg h;
    public final transient Object[] n;
    public final transient boolean r;

    public rlg(idg idgVar, Object[] objArr) {
        super((byte) 1);
        this.h = idgVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        nig nigVar = this.f;
        if (nigVar == null) {
            nigVar = new mlg(this);
            this.f = nigVar;
        }
        return nigVar.c(objArr);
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
        nig nigVar = this.f;
        if (nigVar == null) {
            nigVar = new mlg(this);
            this.f = nigVar;
        }
        return nigVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
