package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class drf extends bnf {
    public final transient rhd h;
    public final transient Object[] n;
    public final transient boolean r;

    public drf(rhd rhdVar, Object[] objArr) {
        super((byte) 2);
        this.h = rhdVar;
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
        ohf ohfVar = this.f;
        if (ohfVar == null) {
            ohfVar = new rqf(this);
            this.f = ohfVar;
        }
        return ohfVar.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        ohf ohfVar = this.f;
        if (ohfVar == null) {
            ohfVar = new rqf(this);
            this.f = ohfVar;
        }
        return ohfVar.listIterator(0);
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
