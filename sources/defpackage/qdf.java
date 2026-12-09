package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class qdf extends AbstractList implements a5f, RandomAccess {
    public final l4f a;

    public qdf(l4f l4fVar) {
        this.a = l4fVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(nwe nweVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        cqd cqdVar = new cqd((byte) 3);
        cqdVar.b = this.a.iterator();
        return cqdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        bde bdeVar = new bde((byte) 1);
        bdeVar.b = this.a.listIterator(i);
        return bdeVar;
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
    public final a5f zze() {
        return this;
    }
}
