package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class ktd extends fqd {
    public final transient pmd h;
    public final transient Object[] n;
    public final transient boolean r;

    public ktd(pmd pmdVar, Object[] objArr) {
        super((byte) 0);
        this.h = pmdVar;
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
        kpd kpdVar = this.f;
        if (kpdVar == null) {
            kpdVar = new ftd(this);
            this.f = kpdVar;
        }
        return kpdVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        kpd kpdVar = this.f;
        if (kpdVar == null) {
            kpdVar = new ftd(this);
            this.f = kpdVar;
        }
        return kpdVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
