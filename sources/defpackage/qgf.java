package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class qgf extends p4f implements fhf, RandomAccess {
    public final ArrayList b;

    static {
        new qgf(10).a = false;
    }

    public qgf(int i) {
        this(new ArrayList(i));
    }

    @Override
    public final void add(int i, Object obj) {
        f();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override
    public final boolean addAll(int i, Collection collection) {
        f();
        if (collection instanceof fhf) {
            collection = ((fhf) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override
    public final void clear() {
        f();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override
    public final void e(t8f t8fVar) {
        f();
        this.b.add(t8fVar);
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
        if (obj instanceof t8f) {
            t8f t8fVar = (t8f) obj;
            Charset charset = hef.a;
            if (t8fVar.g() == 0) {
                str = "";
            } else {
                str = new String(t8fVar.b, t8fVar.m(), t8fVar.g(), charset);
            }
            int m = t8fVar.m();
            byte[] bArr = t8fVar.b;
            if (rqf.a.c(m, t8fVar.g() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, hef.a);
        if (rqf.a.c(0, bArr2.length, bArr2)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override
    public final Object remove(int i) {
        f();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof t8f) {
            t8f t8fVar = (t8f) remove;
            Charset charset = hef.a;
            if (t8fVar.g() == 0) {
                return "";
            }
            return new String(t8fVar.b, t8fVar.m(), t8fVar.g(), charset);
        }
        return new String((byte[]) remove, hef.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        f();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof t8f) {
            t8f t8fVar = (t8f) obj2;
            Charset charset = hef.a;
            if (t8fVar.g() == 0) {
                return "";
            }
            return new String(t8fVar.b, t8fVar.m(), t8fVar.g(), charset);
        }
        return new String((byte[]) obj2, hef.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final lff zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new qgf(arrayList2);
        }
        ce8.d();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final fhf zze() {
        if (this.a) {
            return new upf(this);
        }
        return this;
    }

    public qgf(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
