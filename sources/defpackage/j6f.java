package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class j6f extends iue implements y6f, RandomAccess {
    public final ArrayList b;

    static {
        new j6f(10).a = false;
    }

    public j6f(int i) {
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
        if (collection instanceof y6f) {
            collection = ((y6f) collection).zzd();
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
    public final void e(mye myeVar) {
        h();
        this.b.add(myeVar);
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
        if (obj instanceof mye) {
            mye myeVar = (mye) obj;
            Charset charset = a4f.a;
            if (myeVar.i() == 0) {
                str = "";
            } else {
                str = new String(myeVar.b, myeVar.m(), myeVar.i(), charset);
            }
            int m = myeVar.m();
            byte[] bArr = myeVar.b;
            if (lgf.a.c(m, myeVar.i() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, a4f.a);
        if (lgf.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof mye) {
            mye myeVar = (mye) remove;
            Charset charset = a4f.a;
            if (myeVar.i() == 0) {
                return "";
            }
            return new String(myeVar.b, myeVar.m(), myeVar.i(), charset);
        }
        return new String((byte[]) remove, a4f.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof mye) {
            mye myeVar = (mye) obj2;
            Charset charset = a4f.a;
            if (myeVar.i() == 0) {
                return "";
            }
            return new String(myeVar.b, myeVar.m(), myeVar.i(), charset);
        }
        return new String((byte[]) obj2, a4f.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final e5f zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new j6f(arrayList2);
        }
        ld8.h();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final y6f zze() {
        if (this.a) {
            return new off(this);
        }
        return this;
    }

    public j6f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
