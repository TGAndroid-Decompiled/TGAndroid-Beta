package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class lsf extends AbstractList implements RandomAccess, zqf {
    public final xqf a;

    public lsf(xqf xqfVar) {
        this.a = xqfVar;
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
        return new ond(this);
    }

    @Override
    public final ListIterator listIterator(int i) {
        return new nae(this, i);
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
    public final zqf zzd() {
        return this;
    }
}
