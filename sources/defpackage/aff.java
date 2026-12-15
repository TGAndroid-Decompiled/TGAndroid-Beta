package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class aff extends AbstractList implements k6f, RandomAccess {
    public final v5f a;

    public aff(v5f v5fVar) {
        this.a = v5fVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(yxe yxeVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        nrd nrdVar = new nrd((byte) 3);
        nrdVar.b = this.a.iterator();
        return nrdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        mee meeVar = new mee((byte) 1);
        meeVar.b = this.a.listIterator(i);
        return meeVar;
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
    public final k6f zze() {
        return this;
    }
}
