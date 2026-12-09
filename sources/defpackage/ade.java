package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class ade extends AbstractList implements k0e, RandomAccess {
    public final zzd a;

    public ade(zzd zzdVar) {
        this.a = zzdVar;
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
        cqd cqdVar = new cqd((byte) 2);
        cqdVar.b = this.a.iterator();
        return cqdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        bde bdeVar = new bde((byte) 0);
        bdeVar.b = this.a.listIterator(i);
        return bdeVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final k0e g() {
        return this;
    }
}
