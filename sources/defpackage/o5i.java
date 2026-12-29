package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class o5i extends AbstractList implements zwh, RandomAccess {
    public final kwh a;

    public o5i(kwh kwhVar) {
        this.a = kwhVar;
    }

    @Override
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void f(noh nohVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        fig figVar = new fig((byte) 3);
        figVar.b = this.a.iterator();
        return figVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        d5h d5hVar = new d5h((byte) 1);
        d5hVar.b = this.a.listIterator(i);
        return d5hVar;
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
    public final zwh zze() {
        return this;
    }
}
