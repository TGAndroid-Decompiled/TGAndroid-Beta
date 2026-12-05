package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class cce extends AbstractList implements nzd, RandomAccess {
    public final czd a;

    public cce(czd czdVar) {
        this.a = czdVar;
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
        epd epdVar = new epd((byte) 2);
        epdVar.b = this.a.iterator();
        return epdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        dce dceVar = new dce((byte) 0);
        dceVar.b = this.a.listIterator(i);
        return dceVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final nzd g() {
        return this;
    }
}
