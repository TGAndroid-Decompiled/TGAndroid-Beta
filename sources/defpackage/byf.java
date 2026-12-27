package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class byf extends emf implements myf, RandomAccess {
    public final ArrayList b;

    static {
        new byf(10).a = false;
    }

    public byf(int i) {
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
        if (collection instanceof myf) {
            collection = ((myf) collection).d();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.byf.get(int):java.lang.Object");
    }

    @Override
    public final lwf i(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new byf(arrayList2);
        }
        lf8.d();
        return null;
    }

    @Override
    public final myf j() {
        if (this.a) {
            return new abg(this);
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
        if (remove instanceof cpf) {
            cpf cpfVar = (cpf) remove;
            Charset charset = dvf.a;
            if (cpfVar.size() == 0) {
                return "";
            }
            return new String(cpfVar.b, cpfVar.c(), cpfVar.size(), charset);
        }
        return new String((byte[]) remove, dvf.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof cpf) {
            cpf cpfVar = (cpf) obj2;
            Charset charset = dvf.a;
            if (cpfVar.size() == 0) {
                return "";
            }
            return new String(cpfVar.b, cpfVar.c(), cpfVar.size(), charset);
        }
        return new String((byte[]) obj2, dvf.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    public byf(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
