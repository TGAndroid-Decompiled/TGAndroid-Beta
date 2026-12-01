package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class n9e extends AbstractList implements xwd, RandomAccess {
    public final mwd a;

    public n9e(mwd mwdVar) {
        this.a = mwdVar;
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
        omd omdVar = new omd((byte) 2);
        omdVar.b = this.a.iterator();
        return omdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        o9e o9eVar = new o9e((byte) 0);
        o9eVar.b = this.a.listIterator(i);
        return o9eVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final xwd g() {
        return this;
    }
}
