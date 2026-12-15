package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class vee extends AbstractList implements g2e, RandomAccess {
    public final v1e a;

    public vee(v1e v1eVar) {
        this.a = v1eVar;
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
        xrd xrdVar = new xrd((byte) 2);
        xrdVar.b = this.a.iterator();
        return xrdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        wee weeVar = new wee((byte) 0);
        weeVar.b = this.a.listIterator(i);
        return weeVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final g2e g() {
        return this;
    }
}
