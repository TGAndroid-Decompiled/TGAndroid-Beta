package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class fpe extends AbstractList implements pce, RandomAccess {
    public final ece a;

    public fpe(ece eceVar) {
        this.a = eceVar;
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
        i2e i2eVar = new i2e((byte) 2);
        i2eVar.b = this.a.iterator();
        return i2eVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        gpe gpeVar = new gpe((byte) 0);
        gpeVar.b = this.a.listIterator(i);
        return gpeVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final pce i() {
        return this;
    }
}
