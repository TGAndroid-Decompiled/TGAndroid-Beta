package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class c4f extends bse implements r4f, RandomAccess {
    public final ArrayList b;

    static {
        new c4f(10).a = false;
    }

    public c4f(int i) {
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
        if (collection instanceof r4f) {
            collection = ((r4f) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override
    public final void e(fwe fweVar) {
        h();
        this.b.add(fweVar);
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
        if (obj instanceof fwe) {
            fwe fweVar = (fwe) obj;
            Charset charset = t1f.a;
            if (fweVar.i() == 0) {
                str = "";
            } else {
                str = new String(fweVar.b, fweVar.m(), fweVar.i(), charset);
            }
            int m = fweVar.m();
            byte[] bArr = fweVar.b;
            if (fef.a.c(m, fweVar.i() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, t1f.a);
        if (fef.a.c(0, bArr2.length, bArr2)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof fwe) {
            fwe fweVar = (fwe) remove;
            Charset charset = t1f.a;
            if (fweVar.i() == 0) {
                return "";
            }
            return new String(fweVar.b, fweVar.m(), fweVar.i(), charset);
        }
        return new String((byte[]) remove, t1f.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof fwe) {
            fwe fweVar = (fwe) obj2;
            Charset charset = t1f.a;
            if (fweVar.i() == 0) {
                return "";
            }
            return new String(fweVar.b, fweVar.m(), fweVar.i(), charset);
        }
        return new String((byte[]) obj2, t1f.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final x2f zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new c4f(arrayList2);
        }
        dc8.i();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final r4f zze() {
        if (this.a) {
            return new idf(this);
        }
        return this;
    }

    public c4f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
