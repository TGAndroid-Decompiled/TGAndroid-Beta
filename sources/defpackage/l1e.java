package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class l1e extends npd implements w1e, RandomAccess {
    public final ArrayList b;

    static {
        new l1e(10).a = false;
    }

    public l1e(int i) {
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
        if (collection instanceof w1e) {
            collection = ((w1e) collection).c();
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
    public final uzd f(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new l1e(arrayList2);
        }
        fd8.h();
        return null;
    }

    @Override
    public final w1e g() {
        if (this.a) {
            return new lee(this);
        }
        return this;
    }

    @Override
    public final java.lang.Object get(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l1e.get(int):java.lang.Object");
    }

    @Override
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof msd) {
            msd msdVar = (msd) remove;
            Charset charset = myd.a;
            if (msdVar.size() == 0) {
                return "";
            }
            return new String(msdVar.b, msdVar.h(), msdVar.size(), charset);
        }
        return new String((byte[]) remove, myd.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof msd) {
            msd msdVar = (msd) obj2;
            Charset charset = myd.a;
            if (msdVar.size() == 0) {
                return "";
            }
            return new String(msdVar.b, msdVar.h(), msdVar.size(), charset);
        }
        return new String((byte[]) obj2, myd.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    public l1e(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
