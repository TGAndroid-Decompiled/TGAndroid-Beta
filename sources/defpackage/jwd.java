package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class jwd extends lkd implements uwd, RandomAccess {
    public final ArrayList b;

    static {
        new jwd(10).a = false;
    }

    public jwd(int i) {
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
        if (collection instanceof uwd) {
            collection = ((uwd) collection).c();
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
    public final tud f(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new jwd(arrayList2);
        }
        we8.d();
        return null;
    }

    @Override
    public final uwd g() {
        if (this.a) {
            return new k9e(this);
        }
        return this;
    }

    @Override
    public final java.lang.Object get(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jwd.get(int):java.lang.Object");
    }

    @Override
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof lnd) {
            lnd lndVar = (lnd) remove;
            Charset charset = ltd.a;
            if (lndVar.size() == 0) {
                return "";
            }
            return new String(lndVar.b, lndVar.h(), lndVar.size(), charset);
        }
        return new String((byte[]) remove, ltd.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof lnd) {
            lnd lndVar = (lnd) obj2;
            Charset charset = ltd.a;
            if (lndVar.size() == 0) {
                return "";
            }
            return new String(lndVar.b, lndVar.h(), lndVar.size(), charset);
        }
        return new String((byte[]) obj2, ltd.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    public jwd(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
