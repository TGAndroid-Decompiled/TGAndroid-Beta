package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public final class t6g extends o4g implements RandomAccess, v6g {
    public final List b;

    static {
        new t6g();
    }

    public t6g(int i) {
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
        if (collection instanceof v6g) {
            collection = ((v6g) collection).zzh();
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
        if (obj instanceof a5g) {
            a5g a5gVar = (a5g) obj;
            Charset charset = h6g.a;
            if (a5gVar.h() == 0) {
                str = "";
            } else {
                str = new String(a5gVar.b, 0, a5gVar.h(), charset);
            }
            int h = a5gVar.h();
            byte[] bArr = a5gVar.b;
            l8g.a.getClass();
            if (rud.b(h, bArr)) {
                list.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, h6g.a);
        rud rudVar = l8g.a;
        int length = bArr2.length;
        rudVar.getClass();
        if (rud.b(length, bArr2)) {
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
        if (remove instanceof a5g) {
            a5g a5gVar = (a5g) remove;
            Charset charset = h6g.a;
            if (a5gVar.h() == 0) {
                return "";
            }
            return new String(a5gVar.b, 0, a5gVar.h(), charset);
        }
        return new String((byte[]) remove, h6g.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof a5g) {
            a5g a5gVar = (a5g) obj2;
            Charset charset = h6g.a;
            if (a5gVar.h() == 0) {
                return "";
            }
            return new String(a5gVar.b, 0, a5gVar.h(), charset);
        }
        return new String((byte[]) obj2, h6g.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final v6g zzd() {
        if (this.a) {
            return new h8g(this);
        }
        return this;
    }

    @Override
    public final g6g zzg(int i) {
        List list = this.b;
        if (i >= list.size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(list);
            return new t6g(arrayList);
        }
        qe8.d();
        return null;
    }

    @Override
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public t6g(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public t6g() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
