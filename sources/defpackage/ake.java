package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class ake extends j0e {
    public static final ake c;
    public final ArrayList b;

    static {
        ake akeVar = new ake(new ArrayList(10));
        c = akeVar;
        akeVar.a = false;
    }

    public ake(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final void add(int i, Object obj) {
        f();
        this.b.add(i, obj);
        ((AbstractList) this).modCount++;
    }

    @Override
    public final Object get(int i) {
        return this.b.get(i);
    }

    @Override
    public final oae h(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new ake(arrayList2);
        }
        ce8.d();
        return null;
    }

    @Override
    public final Object remove(int i) {
        f();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        return remove;
    }

    @Override
    public final Object set(int i, Object obj) {
        f();
        Object obj2 = this.b.set(i, obj);
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override
    public final int size() {
        return this.b.size();
    }
}
