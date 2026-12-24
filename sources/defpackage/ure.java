package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class ure extends AbstractList implements gfe, RandomAccess {
    public final vee a;

    public ure(vee veeVar) {
        this.a = veeVar;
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
        w4e w4eVar = new w4e((byte) 2);
        w4eVar.b = this.a.iterator();
        return w4eVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        vre vreVar = new vre((byte) 0);
        vreVar.b = this.a.listIterator(i);
        return vreVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final gfe j() {
        return this;
    }
}
