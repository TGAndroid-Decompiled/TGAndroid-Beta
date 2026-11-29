package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class u7f extends AbstractList implements eze, RandomAccess {
    public final pye a;

    public u7f(pye pyeVar) {
        this.a = pyeVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(sqe sqeVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        fkd fkdVar = new fkd((byte) 3);
        fkdVar.b = this.a.iterator();
        return fkdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        g7e g7eVar = new g7e((byte) 1);
        g7eVar.b = this.a.listIterator(i);
        return g7eVar;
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
    public final eze zze() {
        return this;
    }
}
