package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public final class syf extends nwf implements RandomAccess, uyf {
    public final List b;

    static {
        new syf();
    }

    public syf(int i) {
        super(true);
        ArrayList arrayList = new ArrayList(i);
        this.b = arrayList;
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
        if (collection instanceof uyf) {
            collection = ((uyf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override
    public final String get(int i) {
        String str;
        List list = this.b;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zwf) {
            zwf zwfVar = (zwf) obj;
            Charset charset = gyf.a;
            if (zwfVar.j() == 0) {
                str = "";
            } else {
                str = new String(zwfVar.b, 0, zwfVar.j(), charset);
            }
            int j = zwfVar.j();
            byte[] bArr = zwfVar.b;
            k0g.a.getClass();
            if (rud.b(j, bArr)) {
                list.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, gyf.a);
        rud rudVar = k0g.a;
        int length = bArr2.length;
        rudVar.getClass();
        if (rud.b(length, bArr2)) {
            list.set(i, str2);
        }
        return str2;
    }

    @Override
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof zwf) {
            zwf zwfVar = (zwf) remove;
            Charset charset = gyf.a;
            if (zwfVar.j() == 0) {
                return "";
            }
            return new String(zwfVar.b, 0, zwfVar.j(), charset);
        }
        return new String((byte[]) remove, gyf.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof zwf) {
            zwf zwfVar = (zwf) obj2;
            Charset charset = gyf.a;
            if (zwfVar.j() == 0) {
                return "";
            }
            return new String(zwfVar.b, 0, zwfVar.j(), charset);
        }
        return new String((byte[]) obj2, gyf.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final uyf zzd() {
        if (this.a) {
            return new g0g(this);
        }
        return this;
    }

    @Override
    public final fyf zzg(int i) {
        List list = this.b;
        if (i >= list.size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(list);
            return new syf(arrayList);
        }
        ze8.h();
        return null;
    }

    @Override
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public syf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public syf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
