package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class dye extends cme implements sye, RandomAccess {
    public final ArrayList b;

    static {
        new dye(10).a = false;
    }

    public dye(int i) {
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
        if (collection instanceof sye) {
            collection = ((sye) collection).zzd();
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
    public final void e(gqe gqeVar) {
        h();
        this.b.add(gqeVar);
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
        if (obj instanceof gqe) {
            gqe gqeVar = (gqe) obj;
            Charset charset = uve.a;
            if (gqeVar.i() == 0) {
                str = "";
            } else {
                str = new String(gqeVar.b, gqeVar.m(), gqeVar.i(), charset);
            }
            int m = gqeVar.m();
            byte[] bArr = gqeVar.b;
            if (e8f.a.c(m, gqeVar.i() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, uve.a);
        if (e8f.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof gqe) {
            gqe gqeVar = (gqe) remove;
            Charset charset = uve.a;
            if (gqeVar.i() == 0) {
                return "";
            }
            return new String(gqeVar.b, gqeVar.m(), gqeVar.i(), charset);
        }
        return new String((byte[]) remove, uve.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof gqe) {
            gqe gqeVar = (gqe) obj2;
            Charset charset = uve.a;
            if (gqeVar.i() == 0) {
                return "";
            }
            return new String(gqeVar.b, gqeVar.m(), gqeVar.i(), charset);
        }
        return new String((byte[]) obj2, uve.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final ywe zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new dye(arrayList2);
        }
        q09.c();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final sye zze() {
        if (this.a) {
            return new i7f(this);
        }
        return this;
    }

    public dye(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
