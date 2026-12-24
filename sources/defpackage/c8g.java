package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public final class c8g extends x5g implements RandomAccess, e8g {
    public final List b;

    static {
        new c8g();
    }

    public c8g(int i) {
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
        if (collection instanceof e8g) {
            collection = ((e8g) collection).zzh();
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
        if (obj instanceof j6g) {
            j6g j6gVar = (j6g) obj;
            Charset charset = q7g.a;
            if (j6gVar.h() == 0) {
                str = "";
            } else {
                str = new String(j6gVar.b, 0, j6gVar.h(), charset);
            }
            int h = j6gVar.h();
            byte[] bArr = j6gVar.b;
            u9g.a.getClass();
            if (awd.b(h, bArr)) {
                list.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, q7g.a);
        awd awdVar = u9g.a;
        int length = bArr2.length;
        awdVar.getClass();
        if (awd.b(length, bArr2)) {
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
        if (remove instanceof j6g) {
            j6g j6gVar = (j6g) remove;
            Charset charset = q7g.a;
            if (j6gVar.h() == 0) {
                return "";
            }
            return new String(j6gVar.b, 0, j6gVar.h(), charset);
        }
        return new String((byte[]) remove, q7g.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof j6g) {
            j6g j6gVar = (j6g) obj2;
            Charset charset = q7g.a;
            if (j6gVar.h() == 0) {
                return "";
            }
            return new String(j6gVar.b, 0, j6gVar.h(), charset);
        }
        return new String((byte[]) obj2, q7g.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final e8g zzd() {
        if (this.a) {
            return new q9g(this);
        }
        return this;
    }

    @Override
    public final p7g zzg(int i) {
        List list = this.b;
        if (i >= list.size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(list);
            return new c8g(arrayList);
        }
        qf8.d();
        return null;
    }

    @Override
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public c8g(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public c8g() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
