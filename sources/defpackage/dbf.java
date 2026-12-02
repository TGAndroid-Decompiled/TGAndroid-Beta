package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class dbf extends AbstractList implements m2f, RandomAccess {
    public final x1f a;

    public dbf(x1f x1fVar) {
        this.a = x1fVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(aue aueVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        pnd pndVar = new pnd((byte) 3);
        pndVar.b = this.a.iterator();
        return pndVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        oae oaeVar = new oae((byte) 1);
        oaeVar.b = this.a.listIterator(i);
        return oaeVar;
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
    public final m2f zze() {
        return this;
    }
}
