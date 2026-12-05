package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class n3f extends lre implements c4f, RandomAccess {
    public final ArrayList b;

    static {
        new n3f(10).a = false;
    }

    public n3f(int i) {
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
        if (collection instanceof c4f) {
            collection = ((c4f) collection).zzd();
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
    public final void e(pve pveVar) {
        h();
        this.b.add(pveVar);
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
        if (obj instanceof pve) {
            pve pveVar = (pve) obj;
            Charset charset = e1f.a;
            if (pveVar.i() == 0) {
                str = "";
            } else {
                str = new String(pveVar.b, pveVar.m(), pveVar.i(), charset);
            }
            int m = pveVar.m();
            byte[] bArr = pveVar.b;
            if (odf.a.c(m, pveVar.i() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, e1f.a);
        if (odf.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof pve) {
            pve pveVar = (pve) remove;
            Charset charset = e1f.a;
            if (pveVar.i() == 0) {
                return "";
            }
            return new String(pveVar.b, pveVar.m(), pveVar.i(), charset);
        }
        return new String((byte[]) remove, e1f.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof pve) {
            pve pveVar = (pve) obj2;
            Charset charset = e1f.a;
            if (pveVar.i() == 0) {
                return "";
            }
            return new String(pveVar.b, pveVar.m(), pveVar.i(), charset);
        }
        return new String((byte[]) obj2, e1f.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final i2f zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new n3f(arrayList2);
        }
        ab8.i();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final c4f zze() {
        if (this.a) {
            return new rcf(this);
        }
        return this;
    }

    public n3f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
