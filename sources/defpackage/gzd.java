package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class gzd extends jnd implements rzd, RandomAccess {
    public final ArrayList b;

    static {
        new gzd(10).a = false;
    }

    public gzd(int i) {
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
        if (collection instanceof rzd) {
            collection = ((rzd) collection).c();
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
    public final qxd f(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new gzd(arrayList2);
        }
        hb8.i();
        return null;
    }

    @Override
    public final rzd g() {
        if (this.a) {
            return new hce(this);
        }
        return this;
    }

    @Override
    public final java.lang.Object get(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gzd.get(int):java.lang.Object");
    }

    @Override
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof iqd) {
            iqd iqdVar = (iqd) remove;
            Charset charset = iwd.a;
            if (iqdVar.size() == 0) {
                return "";
            }
            return new String(iqdVar.b, iqdVar.h(), iqdVar.size(), charset);
        }
        return new String((byte[]) remove, iwd.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof iqd) {
            iqd iqdVar = (iqd) obj2;
            Charset charset = iwd.a;
            if (iqdVar.size() == 0) {
                return "";
            }
            return new String(iqdVar.b, iqdVar.h(), iqdVar.size(), charset);
        }
        return new String((byte[]) obj2, iwd.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    public gzd(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
