package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class o9e extends AbstractList implements ywd, RandomAccess {
    public final nwd a;

    public o9e(nwd nwdVar) {
        this.a = nwdVar;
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
        pmd pmdVar = new pmd((byte) 2);
        pmdVar.b = this.a.iterator();
        return pmdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        p9e p9eVar = new p9e((byte) 0);
        p9eVar.b = this.a.listIterator(i);
        return p9eVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final ywd g() {
        return this;
    }
}
