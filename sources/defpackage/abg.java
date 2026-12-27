package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class abg extends AbstractList implements myf, RandomAccess {
    public final byf a;

    public abg(byf byfVar) {
        this.a = byfVar;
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
        dof dofVar = new dof((byte) 2);
        dofVar.b = this.a.iterator();
        return dofVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        bbg bbgVar = new bbg((byte) 0);
        bbgVar.b = this.a.listIterator(i);
        return bbgVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final myf j() {
        return this;
    }
}
