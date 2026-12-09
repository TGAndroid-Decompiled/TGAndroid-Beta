package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class l4f extends jse implements a5f, RandomAccess {
    public final ArrayList b;

    static {
        new l4f(10).a = false;
    }

    public l4f(int i) {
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
        if (collection instanceof a5f) {
            collection = ((a5f) collection).zzd();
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
    public final void e(nwe nweVar) {
        h();
        this.b.add(nweVar);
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
        if (obj instanceof nwe) {
            nwe nweVar = (nwe) obj;
            Charset charset = c2f.a;
            if (nweVar.i() == 0) {
                str = "";
            } else {
                str = new String(nweVar.b, nweVar.m(), nweVar.i(), charset);
            }
            int m = nweVar.m();
            byte[] bArr = nweVar.b;
            if (nef.a.c(m, nweVar.i() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, c2f.a);
        if (nef.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof nwe) {
            nwe nweVar = (nwe) remove;
            Charset charset = c2f.a;
            if (nweVar.i() == 0) {
                return "";
            }
            return new String(nweVar.b, nweVar.m(), nweVar.i(), charset);
        }
        return new String((byte[]) remove, c2f.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof nwe) {
            nwe nweVar = (nwe) obj2;
            Charset charset = c2f.a;
            if (nweVar.i() == 0) {
                return "";
            }
            return new String(nweVar.b, nweVar.m(), nweVar.i(), charset);
        }
        return new String((byte[]) obj2, c2f.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final g3f zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new l4f(arrayList2);
        }
        mc8.i();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final a5f zze() {
        if (this.a) {
            return new qdf(this);
        }
        return this;
    }

    public l4f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
