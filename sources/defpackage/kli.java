package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public final class kli extends fji implements RandomAccess, mli {
    public final List b;

    static {
        new kli();
    }

    public kli(int i) {
        super(true);
        ArrayList arrayList = new ArrayList(i);
        this.b = arrayList;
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
        if (collection instanceof mli) {
            collection = ((mli) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override
    public final String get(int i) {
        String str;
        List list = this.b;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof rji) {
            rji rjiVar = (rji) obj;
            Charset charset = yki.a;
            if (rjiVar.h() == 0) {
                str = "";
            } else {
                str = new String(rjiVar.b, 0, rjiVar.h(), charset);
            }
            int h = rjiVar.h();
            byte[] bArr = rjiVar.b;
            cni.a.getClass();
            if (k9g.b(h, bArr)) {
                list.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, yki.a);
        k9g k9gVar = cni.a;
        int length = bArr2.length;
        k9gVar.getClass();
        if (k9g.b(length, bArr2)) {
            list.set(i, str2);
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
        if (remove instanceof rji) {
            rji rjiVar = (rji) remove;
            Charset charset = yki.a;
            if (rjiVar.h() == 0) {
                return "";
            }
            return new String(rjiVar.b, 0, rjiVar.h(), charset);
        }
        return new String((byte[]) remove, yki.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof rji) {
            rji rjiVar = (rji) obj2;
            Charset charset = yki.a;
            if (rjiVar.h() == 0) {
                return "";
            }
            return new String(rjiVar.b, 0, rjiVar.h(), charset);
        }
        return new String((byte[]) obj2, yki.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final mli zzd() {
        if (this.a) {
            return new ymi(this);
        }
        return this;
    }

    @Override
    public final xki zzg(int i) {
        List list = this.b;
        if (i >= list.size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(list);
            return new kli(arrayList);
        }
        s98.d();
        return null;
    }

    @Override
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public kli(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public kli() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
