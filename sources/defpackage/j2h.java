package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class j2h extends iqg implements y2h, RandomAccess {
    public final ArrayList b;

    static {
        new j2h(10).a = false;
    }

    public j2h(int i) {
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
        if (collection instanceof y2h) {
            collection = ((y2h) collection).zzd();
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
    public final void f(mug mugVar) {
        c();
        this.b.add(mugVar);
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
        if (obj instanceof mug) {
            mug mugVar = (mug) obj;
            Charset charset = a0h.a;
            if (mugVar.g() == 0) {
                str = "";
            } else {
                str = new String(mugVar.b, mugVar.m(), mugVar.g(), charset);
            }
            int m = mugVar.m();
            byte[] bArr = mugVar.b;
            if (kch.a.c(m, mugVar.g() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, a0h.a);
        if (kch.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof mug) {
            mug mugVar = (mug) remove;
            Charset charset = a0h.a;
            if (mugVar.g() == 0) {
                return "";
            }
            return new String(mugVar.b, mugVar.m(), mugVar.g(), charset);
        }
        return new String((byte[]) remove, a0h.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof mug) {
            mug mugVar = (mug) obj2;
            Charset charset = a0h.a;
            if (mugVar.g() == 0) {
                return "";
            }
            return new String(mugVar.b, mugVar.m(), mugVar.g(), charset);
        }
        return new String((byte[]) obj2, a0h.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final e1h zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new j2h(arrayList2);
        }
        lf8.d();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final y2h zze() {
        if (this.a) {
            return new nbh(this);
        }
        return this;
    }

    public j2h(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
