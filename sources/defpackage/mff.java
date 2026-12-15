package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class mff extends AbstractList implements w6f, RandomAccess {
    public final h6f a;

    public mff(h6f h6fVar) {
        this.a = h6fVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(kye kyeVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        zrd zrdVar = new zrd((byte) 3);
        zrdVar.b = this.a.iterator();
        return zrdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        yee yeeVar = new yee((byte) 1);
        yeeVar.b = this.a.listIterator(i);
        return yeeVar;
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
    public final w6f zze() {
        return this;
    }
}
