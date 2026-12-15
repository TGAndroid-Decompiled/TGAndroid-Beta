package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class off extends AbstractList implements y6f, RandomAccess {
    public final j6f a;

    public off(j6f j6fVar) {
        this.a = j6fVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(mye myeVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        bsd bsdVar = new bsd((byte) 3);
        bsdVar.b = this.a.iterator();
        return bsdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        afe afeVar = new afe((byte) 1);
        afeVar.b = this.a.listIterator(i);
        return afeVar;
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
    public final y6f zze() {
        return this;
    }
}
