package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class iie extends AbstractList implements t5e, RandomAccess {
    public final h5e a;

    public iie(h5e h5eVar) {
        this.a = h5eVar;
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
        jvd jvdVar = new jvd((byte) 2);
        jvdVar.b = this.a.iterator();
        return jvdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        jie jieVar = new jie((byte) 0);
        jieVar.b = this.a.listIterator(i);
        return jieVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final t5e h() {
        return this;
    }
}
