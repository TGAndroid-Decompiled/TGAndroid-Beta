package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class lqe extends AbstractList implements xde, RandomAccess {
    public final mde a;

    public lqe(mde mdeVar) {
        this.a = mdeVar;
    }

    @Override
    public final List d() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        n3e n3eVar = new n3e((byte) 2);
        n3eVar.b = this.a.iterator();
        return n3eVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        mqe mqeVar = new mqe((byte) 0);
        mqeVar.b = this.a.listIterator(i);
        return mqeVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final xde j() {
        return this;
    }
}
