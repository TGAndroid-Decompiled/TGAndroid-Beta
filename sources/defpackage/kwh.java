package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class kwh extends jkh implements zwh, RandomAccess {
    public final ArrayList b;

    static {
        new kwh(10).a = false;
    }

    public kwh(int i) {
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
        if (collection instanceof zwh) {
            collection = ((zwh) collection).zzd();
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
    public final void f(noh nohVar) {
        c();
        this.b.add(nohVar);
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
        if (obj instanceof noh) {
            noh nohVar = (noh) obj;
            Charset charset = buh.a;
            if (nohVar.g() == 0) {
                str = "";
            } else {
                str = new String(nohVar.b, nohVar.m(), nohVar.g(), charset);
            }
            int m = nohVar.m();
            byte[] bArr = nohVar.b;
            if (l6i.a.c(m, nohVar.g() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, buh.a);
        if (l6i.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof noh) {
            noh nohVar = (noh) remove;
            Charset charset = buh.a;
            if (nohVar.g() == 0) {
                return "";
            }
            return new String(nohVar.b, nohVar.m(), nohVar.g(), charset);
        }
        return new String((byte[]) remove, buh.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof noh) {
            noh nohVar = (noh) obj2;
            Charset charset = buh.a;
            if (nohVar.g() == 0) {
                return "";
            }
            return new String(nohVar.b, nohVar.m(), nohVar.g(), charset);
        }
        return new String((byte[]) obj2, buh.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final fvh zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new kwh(arrayList2);
        }
        s98.d();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final zwh zze() {
        if (this.a) {
            return new o5i(this);
        }
        return this;
    }

    public kwh(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
