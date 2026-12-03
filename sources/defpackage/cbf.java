package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class cbf extends AbstractList implements l2f, RandomAccess {
    public final w1f a;

    public cbf(w1f w1fVar) {
        this.a = w1fVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(zte zteVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        ond ondVar = new ond((byte) 3);
        ondVar.b = this.a.iterator();
        return ondVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        nae naeVar = new nae((byte) 1);
        naeVar.b = this.a.listIterator(i);
        return naeVar;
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
    public final l2f zze() {
        return this;
    }
}
