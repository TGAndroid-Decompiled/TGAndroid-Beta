package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class f6f extends eue implements u6f, RandomAccess {
    public final ArrayList b;

    static {
        new f6f(10).a = false;
    }

    public f6f(int i) {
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
        if (collection instanceof u6f) {
            collection = ((u6f) collection).zzd();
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
    public final void e(iye iyeVar) {
        h();
        this.b.add(iyeVar);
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
        if (obj instanceof iye) {
            iye iyeVar = (iye) obj;
            Charset charset = w3f.a;
            if (iyeVar.i() == 0) {
                str = "";
            } else {
                str = new String(iyeVar.b, iyeVar.m(), iyeVar.i(), charset);
            }
            int m = iyeVar.m();
            byte[] bArr = iyeVar.b;
            if (hgf.a.c(m, iyeVar.i() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, w3f.a);
        if (hgf.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof iye) {
            iye iyeVar = (iye) remove;
            Charset charset = w3f.a;
            if (iyeVar.i() == 0) {
                return "";
            }
            return new String(iyeVar.b, iyeVar.m(), iyeVar.i(), charset);
        }
        return new String((byte[]) remove, w3f.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof iye) {
            iye iyeVar = (iye) obj2;
            Charset charset = w3f.a;
            if (iyeVar.i() == 0) {
                return "";
            }
            return new String(iyeVar.b, iyeVar.m(), iyeVar.i(), charset);
        }
        return new String((byte[]) obj2, w3f.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final a5f zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new f6f(arrayList2);
        }
        id8.h();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final u6f zze() {
        if (this.a) {
            return new kff(this);
        }
        return this;
    }

    public f6f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
