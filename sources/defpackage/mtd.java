package defpackage;

import java.util.Iterator;
import java.util.Map;
public final class mtd extends tsd {
    public final utd s;

    public mtd(utd utdVar) {
        super((byte) 4);
        this.s = utdVar;
    }

    @Override
    public final dsd B() {
        return new gtd(this);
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
        return mbf.a(this.s.entrySet());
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
    public final vec u() {
        return A().listIterator(0);
    }
}
