package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class cud extends fid implements oud, RandomAccess {
    public final ArrayList b;

    static {
        new cud(10).a = false;
    }

    public cud(int i) {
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
        if (collection instanceof oud) {
            collection = ((oud) collection).c();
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
    public final msd f(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new cud(arrayList2);
        }
        vr8.c();
        return null;
    }

    @Override
    public final oud g() {
        if (this.a) {
            return new f7e(this);
        }
        return this;
    }

    @Override
    public final java.lang.Object get(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cud.get(int):java.lang.Object");
    }

    @Override
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof eld) {
            eld eldVar = (eld) remove;
            Charset charset = erd.a;
            if (eldVar.size() == 0) {
                return "";
            }
            return new String(eldVar.b, eldVar.h(), eldVar.size(), charset);
        }
        return new String((byte[]) remove, erd.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof eld) {
            eld eldVar = (eld) obj2;
            Charset charset = erd.a;
            if (eldVar.size() == 0) {
                return "";
            }
            return new String(eldVar.b, eldVar.h(), eldVar.size(), charset);
        }
        return new String((byte[]) obj2, erd.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    public cud(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
