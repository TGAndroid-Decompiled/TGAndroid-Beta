package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class hce extends AbstractList implements rzd, RandomAccess {
    public final gzd a;

    public hce(gzd gzdVar) {
        this.a = gzdVar;
    }

    @Override
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        jpd jpdVar = new jpd((byte) 2);
        jpdVar.b = this.a.iterator();
        return jpdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        ice iceVar = new ice((byte) 0);
        iceVar.b = this.a.listIterator(i);
        return iceVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final rzd g() {
        return this;
    }
}
