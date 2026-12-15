package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class kff extends AbstractList implements u6f, RandomAccess {
    public final f6f a;

    public kff(f6f f6fVar) {
        this.a = f6fVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(iye iyeVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        xrd xrdVar = new xrd((byte) 3);
        xrdVar.b = this.a.iterator();
        return xrdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        wee weeVar = new wee((byte) 1);
        weeVar.b = this.a.listIterator(i);
        return weeVar;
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
    public final u6f zze() {
        return this;
    }
}
