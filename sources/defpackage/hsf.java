package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class hsf extends AbstractList implements sjf, RandomAccess {
    public final djf a;

    public hsf(djf djfVar) {
        this.a = djfVar;
    }

    @Override
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void f(gbf gbfVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        w4e w4eVar = new w4e((byte) 3);
        w4eVar.b = this.a.iterator();
        return w4eVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        vre vreVar = new vre((byte) 1);
        vreVar.b = this.a.listIterator(i);
        return vreVar;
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
    public final sjf zze() {
        return this;
    }
}
