package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class mae extends AbstractList implements xxd, RandomAccess {
    public final mxd a;

    public mae(mxd mxdVar) {
        this.a = mxdVar;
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
        ond ondVar = new ond((byte) 2);
        ondVar.b = this.a.iterator();
        return ondVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        nae naeVar = new nae((byte) 0);
        naeVar.b = this.a.listIterator(i);
        return naeVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final xxd g() {
        return this;
    }
}
