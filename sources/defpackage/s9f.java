package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class s9f extends qxe implements haf, RandomAccess {
    public final ArrayList b;

    static {
        new s9f(10).a = false;
    }

    public s9f(int i) {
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
        if (collection instanceof haf) {
            collection = ((haf) collection).zzd();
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
    public final void f(u1f u1fVar) {
        c();
        this.b.add(u1fVar);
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
        if (obj instanceof u1f) {
            u1f u1fVar = (u1f) obj;
            Charset charset = j7f.a;
            if (u1fVar.i() == 0) {
                str = "";
            } else {
                str = new String(u1fVar.b, u1fVar.m(), u1fVar.i(), charset);
            }
            int m = u1fVar.m();
            byte[] bArr = u1fVar.b;
            if (ujf.a.c(m, u1fVar.i() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, j7f.a);
        if (ujf.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof u1f) {
            u1f u1fVar = (u1f) remove;
            Charset charset = j7f.a;
            if (u1fVar.i() == 0) {
                return "";
            }
            return new String(u1fVar.b, u1fVar.m(), u1fVar.i(), charset);
        }
        return new String((byte[]) remove, j7f.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof u1f) {
            u1f u1fVar = (u1f) obj2;
            Charset charset = j7f.a;
            if (u1fVar.i() == 0) {
                return "";
            }
            return new String(u1fVar.b, u1fVar.m(), u1fVar.i(), charset);
        }
        return new String((byte[]) obj2, j7f.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final n8f zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new s9f(arrayList2);
        }
        ze8.h();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final haf zze() {
        if (this.a) {
            return new xif(this);
        }
        return this;
    }

    public s9f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
