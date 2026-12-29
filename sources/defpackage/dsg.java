package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class dsg extends ggg implements osg, RandomAccess {
    public final ArrayList b;

    static {
        new dsg(10).a = false;
    }

    public dsg(int i) {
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
        if (collection instanceof osg) {
            collection = ((osg) collection).d();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dsg.get(int):java.lang.Object");
    }

    @Override
    public final mqg i(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new dsg(arrayList2);
        }
        s98.d();
        return null;
    }

    @Override
    public final osg j() {
        if (this.a) {
            return new c5h(this);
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
        if (remove instanceof cjg) {
            cjg cjgVar = (cjg) remove;
            Charset charset = epg.a;
            if (cjgVar.size() == 0) {
                return "";
            }
            return new String(cjgVar.b, cjgVar.c(), cjgVar.size(), charset);
        }
        return new String((byte[]) remove, epg.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof cjg) {
            cjg cjgVar = (cjg) obj2;
            Charset charset = epg.a;
            if (cjgVar.size() == 0) {
                return "";
            }
            return new String(cjgVar.b, cjgVar.c(), cjgVar.size(), charset);
        }
        return new String((byte[]) obj2, epg.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    public dsg(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
