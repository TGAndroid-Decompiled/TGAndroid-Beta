package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class mwd extends okd implements xwd, RandomAccess {
    public final ArrayList b;

    static {
        new mwd(10).a = false;
    }

    public mwd(int i) {
        this(new ArrayList(i));
    }

    @Override
    public final void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof xwd) {
            collection = ((xwd) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override
    public final wud f(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new mwd(arrayList2);
        }
        ze8.d();
        return null;
    }

    @Override
    public final xwd g() {
        if (this.a) {
            return new n9e(this);
        }
        return this;
    }

    @Override
    public final java.lang.Object get(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mwd.get(int):java.lang.Object");
    }

    @Override
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof ond) {
            ond ondVar = (ond) remove;
            Charset charset = otd.a;
            if (ondVar.size() == 0) {
                return "";
            }
            return new String(ondVar.b, ondVar.h(), ondVar.size(), charset);
        }
        return new String((byte[]) remove, otd.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof ond) {
            ond ondVar = (ond) obj2;
            Charset charset = otd.a;
            if (ondVar.size() == 0) {
                return "";
            }
            return new String(ondVar.b, ondVar.h(), ondVar.size(), charset);
        }
        return new String((byte[]) obj2, otd.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    public mwd(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
