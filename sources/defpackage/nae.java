package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class nae extends AbstractList implements yxd, RandomAccess {
    public final nxd a;

    public nae(nxd nxdVar) {
        this.a = nxdVar;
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
        pnd pndVar = new pnd((byte) 2);
        pndVar.b = this.a.iterator();
        return pndVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        oae oaeVar = new oae((byte) 0);
        oaeVar.b = this.a.listIterator(i);
        return oaeVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final yxd g() {
        return this;
    }
}
