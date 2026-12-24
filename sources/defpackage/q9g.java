package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class q9g extends AbstractList implements RandomAccess, e8g {
    public final c8g a;

    public q9g(c8g c8gVar) {
        this.a = c8gVar;
    }

    @Override
    public final Object b(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final Object get(int i) {
        return this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        return new w4e(this);
    }

    @Override
    public final ListIterator listIterator(int i) {
        return new vre(this, i);
    }

    @Override
    public final int size() {
        return this.a.b.size();
    }

    @Override
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override
    public final e8g zzd() {
        return this;
    }
}
