package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class v1i extends AbstractList implements fth, RandomAccess {
    public final qsh a;

    public v1i(qsh qshVar) {
        this.a = qshVar;
    }

    @Override
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void f(tkh tkhVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        leg legVar = new leg((byte) 3);
        legVar.b = this.a.iterator();
        return legVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        j1h j1hVar = new j1h((byte) 1);
        j1hVar.b = this.a.listIterator(i);
        return j1hVar;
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
    public final fth zze() {
        return this;
    }
}
