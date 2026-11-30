package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class r6e extends AbstractList implements cud, RandomAccess {
    public final qtd a;

    public r6e(qtd qtdVar) {
        this.a = qtdVar;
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
        tjd tjdVar = new tjd((byte) 2);
        tjdVar.b = this.a.iterator();
        return tjdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        s6e s6eVar = new s6e((byte) 0);
        s6eVar.b = this.a.listIterator(i);
        return s6eVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final cud g() {
        return this;
    }
}
