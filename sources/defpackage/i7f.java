package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class i7f extends AbstractList implements sye, RandomAccess {
    public final dye a;

    public i7f(dye dyeVar) {
        this.a = dyeVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(gqe gqeVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        tjd tjdVar = new tjd((byte) 3);
        tjdVar.b = this.a.iterator();
        return tjdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        s6e s6eVar = new s6e((byte) 1);
        s6eVar.b = this.a.listIterator(i);
        return s6eVar;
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
    public final sye zze() {
        return this;
    }
}
