package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class k9e extends AbstractList implements uwd, RandomAccess {
    public final jwd a;

    public k9e(jwd jwdVar) {
        this.a = jwdVar;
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
        lmd lmdVar = new lmd((byte) 2);
        lmdVar.b = this.a.iterator();
        return lmdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        l9e l9eVar = new l9e((byte) 0);
        l9eVar.b = this.a.listIterator(i);
        return l9eVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final uwd g() {
        return this;
    }
}
