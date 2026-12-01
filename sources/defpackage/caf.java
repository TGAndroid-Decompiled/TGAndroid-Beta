package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class caf extends AbstractList implements n1f, RandomAccess {
    public final y0f a;

    public caf(y0f y0fVar) {
        this.a = y0fVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(ate ateVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        omd omdVar = new omd((byte) 3);
        omdVar.b = this.a.iterator();
        return omdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        o9e o9eVar = new o9e((byte) 1);
        o9eVar.b = this.a.listIterator(i);
        return o9eVar;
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
    public final n1f zze() {
        return this;
    }
}
