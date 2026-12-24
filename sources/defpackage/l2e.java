package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class l2e extends s1e {
    public final t2e s;

    public l2e(t2e t2eVar) {
        super((byte) 4);
        this.s = t2eVar;
    }

    @Override
    public final d1e B() {
        return new f2e(this);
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
        return mkf.a(this.s.entrySet());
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
    public final xmc u() {
        return A().listIterator(0);
    }
}
