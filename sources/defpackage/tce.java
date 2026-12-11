package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class tce extends AbstractList implements d0e, RandomAccess {
    public final szd a;

    public tce(szd szdVar) {
        this.a = szdVar;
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
        vpd vpdVar = new vpd((byte) 2);
        vpdVar.b = this.a.iterator();
        return vpdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        uce uceVar = new uce((byte) 0);
        uceVar.b = this.a.listIterator(i);
        return uceVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final d0e g() {
        return this;
    }
}
