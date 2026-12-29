package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class c5h extends AbstractList implements osg, RandomAccess {
    public final dsg a;

    public c5h(dsg dsgVar) {
        this.a = dsgVar;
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
        fig figVar = new fig((byte) 2);
        figVar.b = this.a.iterator();
        return figVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        d5h d5hVar = new d5h((byte) 0);
        d5hVar.b = this.a.listIterator(i);
        return d5hVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final osg j() {
        return this;
    }
}
