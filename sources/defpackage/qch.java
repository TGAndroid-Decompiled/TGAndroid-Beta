package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class qch extends AbstractList implements c0h, RandomAccess {
    public final szg a;

    public qch(szg szgVar) {
        this.a = szgVar;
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
        vpg vpgVar = new vpg((byte) 2);
        vpgVar.b = this.a.iterator();
        return vpgVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        rch rchVar = new rch((byte) 0);
        rchVar.b = this.a.listIterator(i);
        return rchVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final c0h j() {
        return this;
    }
}
