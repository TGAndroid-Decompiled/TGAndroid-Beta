package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class nbh extends AbstractList implements y2h, RandomAccess {
    public final j2h a;

    public nbh(j2h j2hVar) {
        this.a = j2hVar;
    }

    @Override
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void f(mug mugVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        dof dofVar = new dof((byte) 3);
        dofVar.b = this.a.iterator();
        return dofVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        bbg bbgVar = new bbg((byte) 1);
        bbgVar.b = this.a.listIterator(i);
        return bbgVar;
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
    public final y2h zze() {
        return this;
    }
}
