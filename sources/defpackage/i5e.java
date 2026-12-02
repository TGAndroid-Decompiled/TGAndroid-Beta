package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class i5e extends pld {
    public static final i5e c;
    public final ArrayList b;

    static {
        i5e i5eVar = new i5e(new ArrayList(10));
        c = i5eVar;
        i5eVar.a = false;
    }

    public i5e(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final void add(int i, Object obj) {
        h();
        this.b.add(i, obj);
        ((AbstractList) this).modCount++;
    }

    @Override
    public final wvd f(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new i5e(arrayList2);
        }
        zf8.d();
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
