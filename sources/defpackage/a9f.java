package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class a9f extends AbstractList implements l0f, RandomAccess {
    public final wze a;

    public a9f(wze wzeVar) {
        this.a = wzeVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(yre yreVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        lld lldVar = new lld((byte) 3);
        lldVar.b = this.a.iterator();
        return lldVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        m8e m8eVar = new m8e((byte) 1);
        m8eVar.b = this.a.listIterator(i);
        return m8eVar;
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
    public final l0f zze() {
        return this;
    }
}
