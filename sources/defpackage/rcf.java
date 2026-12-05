package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class rcf extends AbstractList implements c4f, RandomAccess {
    public final n3f a;

    public rcf(n3f n3fVar) {
        this.a = n3fVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(pve pveVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        epd epdVar = new epd((byte) 3);
        epdVar.b = this.a.iterator();
        return epdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        dce dceVar = new dce((byte) 1);
        dceVar.b = this.a.listIterator(i);
        return dceVar;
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
    public final c4f zze() {
        return this;
    }
}
