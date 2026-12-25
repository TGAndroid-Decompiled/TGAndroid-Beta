package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class mde extends o1e implements xde, RandomAccess {
    public final ArrayList b;

    static {
        new mde(10).a = false;
    }

    public mde(int i) {
        this(new ArrayList(i));
    }

    @Override
    public final void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof xde) {
            collection = ((xde) collection).d();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override
    public final List d() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final java.lang.Object get(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mde.get(int):java.lang.Object");
    }

    @Override
    public final vbe i(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new mde(arrayList2);
        }
        qe8.d();
        return null;
    }

    @Override
    public final xde j() {
        if (this.a) {
            return new lqe(this);
        }
        return this;
    }

    @Override
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof m4e) {
            m4e m4eVar = (m4e) remove;
            Charset charset = nae.a;
            if (m4eVar.size() == 0) {
                return "";
            }
            return new String(m4eVar.b, m4eVar.c(), m4eVar.size(), charset);
        }
        return new String((byte[]) remove, nae.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof m4e) {
            m4e m4eVar = (m4e) obj2;
            Charset charset = nae.a;
            if (m4eVar.size() == 0) {
                return "";
            }
            return new String(m4eVar.b, m4eVar.c(), m4eVar.size(), charset);
        }
        return new String((byte[]) obj2, nae.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    public mde(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
