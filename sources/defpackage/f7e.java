package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class f7e extends AbstractList implements oud, RandomAccess {
    public final cud a;

    public f7e(cud cudVar) {
        this.a = cudVar;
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
        fkd fkdVar = new fkd((byte) 2);
        fkdVar.b = this.a.iterator();
        return fkdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        g7e g7eVar = new g7e((byte) 0);
        g7eVar.b = this.a.listIterator(i);
        return g7eVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final oud g() {
        return this;
    }
}
