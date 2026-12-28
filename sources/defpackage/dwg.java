package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class dwg extends mcg {
    public static final dwg c;
    public final ArrayList b;

    static {
        dwg dwgVar = new dwg(new ArrayList(10));
        c = dwgVar;
        dwgVar.a = false;
    }

    public dwg(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final void add(int i, Object obj) {
        c();
        this.b.add(i, obj);
        ((AbstractList) this).modCount++;
    }

    @Override
    public final Object get(int i) {
        return this.b.get(i);
    }

    @Override
    public final smg i(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new dwg(arrayList2);
        }
        q78.d();
        return null;
    }

    @Override
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        return remove;
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, obj);
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override
    public final int size() {
        return this.b.size();
    }
}
