package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class kog extends mcg implements uog, RandomAccess {
    public final ArrayList b;

    static {
        new kog(10).a = false;
    }

    public kog(int i) {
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
        if (collection instanceof uog) {
            collection = ((uog) collection).d();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kog.get(int):java.lang.Object");
    }

    @Override
    public final smg i(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new kog(arrayList2);
        }
        q78.d();
        return null;
    }

    @Override
    public final uog j() {
        if (this.a) {
            return new i1h(this);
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
        if (remove instanceof ifg) {
            ifg ifgVar = (ifg) remove;
            Charset charset = klg.a;
            if (ifgVar.size() == 0) {
                return "";
            }
            return new String(ifgVar.b, ifgVar.c(), ifgVar.size(), charset);
        }
        return new String((byte[]) remove, klg.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof ifg) {
            ifg ifgVar = (ifg) obj2;
            Charset charset = klg.a;
            if (ifgVar.size() == 0) {
                return "";
            }
            return new String(ifgVar.b, ifgVar.c(), ifgVar.size(), charset);
        }
        return new String((byte[]) obj2, klg.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    public kog(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
