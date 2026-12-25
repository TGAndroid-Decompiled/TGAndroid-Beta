package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class uhf extends t5f implements jif, RandomAccess {
    public final ArrayList b;

    static {
        new uhf(10).a = false;
    }

    public uhf(int i) {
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
        if (collection instanceof jif) {
            collection = ((jif) collection).zzd();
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
    public final void f(x9f x9fVar) {
        c();
        this.b.add(x9fVar);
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
        if (obj instanceof x9f) {
            x9f x9fVar = (x9f) obj;
            Charset charset = lff.a;
            if (x9fVar.g() == 0) {
                str = "";
            } else {
                str = new String(x9fVar.b, x9fVar.m(), x9fVar.g(), charset);
            }
            int m = x9fVar.m();
            byte[] bArr = x9fVar.b;
            if (vrf.a.c(m, x9fVar.g() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, lff.a);
        if (vrf.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof x9f) {
            x9f x9fVar = (x9f) remove;
            Charset charset = lff.a;
            if (x9fVar.g() == 0) {
                return "";
            }
            return new String(x9fVar.b, x9fVar.m(), x9fVar.g(), charset);
        }
        return new String((byte[]) remove, lff.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof x9f) {
            x9f x9fVar = (x9f) obj2;
            Charset charset = lff.a;
            if (x9fVar.g() == 0) {
                return "";
            }
            return new String(x9fVar.b, x9fVar.m(), x9fVar.g(), charset);
        }
        return new String((byte[]) obj2, lff.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final pgf zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new uhf(arrayList2);
        }
        qe8.d();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final jif zze() {
        if (this.a) {
            return new yqf(this);
        }
        return this;
    }

    public uhf(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
