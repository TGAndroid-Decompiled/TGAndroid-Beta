package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class v5f extends ute implements k6f, RandomAccess {
    public final ArrayList b;

    static {
        new v5f(10).a = false;
    }

    public v5f(int i) {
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
        if (collection instanceof k6f) {
            collection = ((k6f) collection).zzd();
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
    public final void e(yxe yxeVar) {
        h();
        this.b.add(yxeVar);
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
        if (obj instanceof yxe) {
            yxe yxeVar = (yxe) obj;
            Charset charset = m3f.a;
            if (yxeVar.i() == 0) {
                str = "";
            } else {
                str = new String(yxeVar.b, yxeVar.m(), yxeVar.i(), charset);
            }
            int m = yxeVar.m();
            byte[] bArr = yxeVar.b;
            if (xff.a.c(m, yxeVar.i() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, m3f.a);
        if (xff.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof yxe) {
            yxe yxeVar = (yxe) remove;
            Charset charset = m3f.a;
            if (yxeVar.i() == 0) {
                return "";
            }
            return new String(yxeVar.b, yxeVar.m(), yxeVar.i(), charset);
        }
        return new String((byte[]) remove, m3f.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof yxe) {
            yxe yxeVar = (yxe) obj2;
            Charset charset = m3f.a;
            if (yxeVar.i() == 0) {
                return "";
            }
            return new String(yxeVar.b, yxeVar.m(), yxeVar.i(), charset);
        }
        return new String((byte[]) obj2, m3f.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final q4f zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new v5f(arrayList2);
        }
        fd8.h();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final k6f zze() {
        if (this.a) {
            return new aff(this);
        }
        return this;
    }

    public v5f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
