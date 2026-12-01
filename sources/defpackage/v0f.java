package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class v0f extends toe implements k1f, RandomAccess {
    public final ArrayList b;

    static {
        new v0f(10).a = false;
    }

    public v0f(int i) {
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
        if (collection instanceof k1f) {
            collection = ((k1f) collection).zzd();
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
    public final void e(xse xseVar) {
        h();
        this.b.add(xseVar);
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
        if (obj instanceof xse) {
            xse xseVar = (xse) obj;
            Charset charset = mye.a;
            if (xseVar.i() == 0) {
                str = "";
            } else {
                str = new String(xseVar.b, xseVar.m(), xseVar.i(), charset);
            }
            int m = xseVar.m();
            byte[] bArr = xseVar.b;
            if (vaf.a.c(m, xseVar.i() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, mye.a);
        if (vaf.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof xse) {
            xse xseVar = (xse) remove;
            Charset charset = mye.a;
            if (xseVar.i() == 0) {
                return "";
            }
            return new String(xseVar.b, xseVar.m(), xseVar.i(), charset);
        }
        return new String((byte[]) remove, mye.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof xse) {
            xse xseVar = (xse) obj2;
            Charset charset = mye.a;
            if (xseVar.i() == 0) {
                return "";
            }
            return new String(xseVar.b, xseVar.m(), xseVar.i(), charset);
        }
        return new String((byte[]) obj2, mye.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final qze zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new v0f(arrayList2);
        }
        we8.d();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final k1f zze() {
        if (this.a) {
            return new z9f(this);
        }
        return this;
    }

    public v0f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
