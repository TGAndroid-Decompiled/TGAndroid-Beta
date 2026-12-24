package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class djf extends c7f implements sjf, RandomAccess {
    public final ArrayList b;

    static {
        new djf(10).a = false;
    }

    public djf(int i) {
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
        if (collection instanceof sjf) {
            collection = ((sjf) collection).zzd();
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
    public final Object e(int i) {
        return this.b.get(i);
    }

    @Override
    public final void f(gbf gbfVar) {
        c();
        this.b.add(gbfVar);
        ((AbstractList) this).modCount++;
    }

    @Override
    public final Object get(int i) {
        String str;
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof gbf) {
            gbf gbfVar = (gbf) obj;
            Charset charset = ugf.a;
            if (gbfVar.g() == 0) {
                str = "";
            } else {
                str = new String(gbfVar.b, gbfVar.m(), gbfVar.g(), charset);
            }
            int m = gbfVar.m();
            byte[] bArr = gbfVar.b;
            if (etf.a.c(m, gbfVar.g() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, ugf.a);
        if (etf.a.c(0, bArr2.length, bArr2)) {
            arrayList.set(i, str2);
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
        if (remove instanceof gbf) {
            gbf gbfVar = (gbf) remove;
            Charset charset = ugf.a;
            if (gbfVar.g() == 0) {
                return "";
            }
            return new String(gbfVar.b, gbfVar.m(), gbfVar.g(), charset);
        }
        return new String((byte[]) remove, ugf.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof gbf) {
            gbf gbfVar = (gbf) obj2;
            Charset charset = ugf.a;
            if (gbfVar.g() == 0) {
                return "";
            }
            return new String(gbfVar.b, gbfVar.m(), gbfVar.g(), charset);
        }
        return new String((byte[]) obj2, ugf.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final yhf zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new djf(arrayList2);
        }
        qf8.d();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final sjf zze() {
        if (this.a) {
            return new hsf(this);
        }
        return this;
    }

    public djf(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
