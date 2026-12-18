package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class h9e extends o8e {
    public final p9e s;

    public h9e(p9e p9eVar) {
        super((byte) 4);
        this.s = p9eVar;
    }

    @Override
    public final z7e B() {
        return new b9e(this);
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.s.get(entry.getKey());
            if (obj2 != null && obj2.equals(entry.getValue())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return wrf.a(this.s.entrySet());
    }

    @Override
    public final Iterator iterator() {
        return A().listIterator(0);
    }

    @Override
    public final int size() {
        return this.s.d.size();
    }

    @Override
    public final xsc u() {
        return A().listIterator(0);
    }
}
