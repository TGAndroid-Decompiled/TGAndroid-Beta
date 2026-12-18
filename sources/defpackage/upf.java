package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class upf extends AbstractList implements fhf, RandomAccess {
    public final qgf a;

    public upf(qgf qgfVar) {
        this.a = qgfVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(t8f t8fVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        i2e i2eVar = new i2e((byte) 3);
        i2eVar.b = this.a.iterator();
        return i2eVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        gpe gpeVar = new gpe((byte) 1);
        gpeVar.b = this.a.listIterator(i);
        return gpeVar;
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
    public final fhf zze() {
        return this;
    }
}
