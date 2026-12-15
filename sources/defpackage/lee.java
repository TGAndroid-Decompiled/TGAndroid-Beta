package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class lee extends AbstractList implements w1e, RandomAccess {
    public final l1e a;

    public lee(l1e l1eVar) {
        this.a = l1eVar;
    }

    @Override
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        nrd nrdVar = new nrd((byte) 2);
        nrdVar.b = this.a.iterator();
        return nrdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        mee meeVar = new mee((byte) 0);
        meeVar.b = this.a.listIterator(i);
        return meeVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final w1e g() {
        return this;
    }
}
