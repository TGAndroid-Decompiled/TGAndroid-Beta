package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class cdi extends AbstractList implements n4i, RandomAccess {
    public final y3i a;

    public cdi(y3i y3iVar) {
        this.a = y3iVar;
    }

    @Override
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void f(bwh bwhVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        vpg vpgVar = new vpg((byte) 3);
        vpgVar.b = this.a.iterator();
        return vpgVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        rch rchVar = new rch((byte) 1);
        rchVar.b = this.a.listIterator(i);
        return rchVar;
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
    public final n4i zze() {
        return this;
    }
}
