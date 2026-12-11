package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class idf extends AbstractList implements r4f, RandomAccess {
    public final c4f a;

    public idf(c4f c4fVar) {
        this.a = c4fVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(fwe fweVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        vpd vpdVar = new vpd((byte) 3);
        vpdVar.b = this.a.iterator();
        return vpdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        uce uceVar = new uce((byte) 1);
        uceVar.b = this.a.listIterator(i);
        return uceVar;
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
    public final r4f zze() {
        return this;
    }
}
