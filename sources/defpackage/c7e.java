package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class c7e extends jnd {
    public static final c7e c;
    public final ArrayList b;

    static {
        c7e c7eVar = new c7e(new ArrayList(10));
        c = c7eVar;
        c7eVar.a = false;
    }

    public c7e(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final void add(int i, Object obj) {
        h();
        this.b.add(i, obj);
        ((AbstractList) this).modCount++;
    }

    @Override
    public final qxd f(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new c7e(arrayList2);
        }
        hb8.i();
        return null;
    }

    @Override
    public final Object get(int i) {
        return this.b.get(i);
    }

    @Override
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        return remove;
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, obj);
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override
    public final int size() {
        return this.b.size();
    }
}
