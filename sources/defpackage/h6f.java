package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class h6f extends gue implements w6f, RandomAccess {
    public final ArrayList b;

    static {
        new h6f(10).a = false;
    }

    public h6f(int i) {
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
        if (collection instanceof w6f) {
            collection = ((w6f) collection).zzd();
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
    public final void e(kye kyeVar) {
        h();
        this.b.add(kyeVar);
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
        if (obj instanceof kye) {
            kye kyeVar = (kye) obj;
            Charset charset = y3f.a;
            if (kyeVar.i() == 0) {
                str = "";
            } else {
                str = new String(kyeVar.b, kyeVar.m(), kyeVar.i(), charset);
            }
            int m = kyeVar.m();
            byte[] bArr = kyeVar.b;
            if (jgf.a.c(m, kyeVar.i() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, y3f.a);
        if (jgf.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof kye) {
            kye kyeVar = (kye) remove;
            Charset charset = y3f.a;
            if (kyeVar.i() == 0) {
                return "";
            }
            return new String(kyeVar.b, kyeVar.m(), kyeVar.i(), charset);
        }
        return new String((byte[]) remove, y3f.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof kye) {
            kye kyeVar = (kye) obj2;
            Charset charset = y3f.a;
            if (kyeVar.i() == 0) {
                return "";
            }
            return new String(kyeVar.b, kyeVar.m(), kyeVar.i(), charset);
        }
        return new String((byte[]) obj2, y3f.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final c5f zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new h6f(arrayList2);
        }
        jd8.h();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final w6f zze() {
        if (this.a) {
            return new mff(this);
        }
        return this;
    }

    public h6f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
