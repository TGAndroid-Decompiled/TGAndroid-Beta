package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class bkg extends ygg {
    public final transient idg h;
    public final transient Object[] n;
    public final transient boolean r;

    public bkg(idg idgVar, Object[] objArr) {
        super((byte) 0);
        this.h = idgVar;
        this.n = objArr;
        this.r = true;
    }

    @Override
    public final int c(Object[] objArr) {
        dgg dggVar = this.f;
        if (dggVar == null) {
            dggVar = new wjg(this);
            this.f = dggVar;
        }
        return dggVar.c(objArr);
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
        dgg dggVar = this.f;
        if (dggVar == null) {
            dggVar = new wjg(this);
            this.f = dggVar;
        }
        return dggVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
