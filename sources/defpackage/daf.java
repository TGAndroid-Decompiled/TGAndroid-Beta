package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class daf extends AbstractList implements o1f, RandomAccess {
    public final z0f a;

    public daf(z0f z0fVar) {
        this.a = z0fVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(bte bteVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        pmd pmdVar = new pmd((byte) 3);
        pmdVar.b = this.a.iterator();
        return pmdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        p9e p9eVar = new p9e((byte) 1);
        p9eVar.b = this.a.listIterator(i);
        return p9eVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override
    public final o1f zze() {
        return this;
    }
}
