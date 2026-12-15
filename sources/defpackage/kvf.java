package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public final class kvf extends ftf implements RandomAccess, mvf {
    public final List b;

    static {
        new kvf();
    }

    public kvf(int i) {
        super(true);
        ArrayList arrayList = new ArrayList(i);
        this.b = arrayList;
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
        if (collection instanceof mvf) {
            collection = ((mvf) collection).zzh();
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
        h();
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
        if (obj instanceof rtf) {
            rtf rtfVar = (rtf) obj;
            Charset charset = yuf.a;
            if (rtfVar.j() == 0) {
                str = "";
            } else {
                str = new String(rtfVar.b, 0, rtfVar.j(), charset);
            }
            int j = rtfVar.j();
            byte[] bArr = rtfVar.b;
            cxf.a.getClass();
            if (jrd.b(j, bArr)) {
                list.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, yuf.a);
        jrd jrdVar = cxf.a;
        int length = bArr2.length;
        jrdVar.getClass();
        if (jrd.b(length, bArr2)) {
            list.set(i, str2);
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
        if (remove instanceof rtf) {
            rtf rtfVar = (rtf) remove;
            Charset charset = yuf.a;
            if (rtfVar.j() == 0) {
                return "";
            }
            return new String(rtfVar.b, 0, rtfVar.j(), charset);
        }
        return new String((byte[]) remove, yuf.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof rtf) {
            rtf rtfVar = (rtf) obj2;
            Charset charset = yuf.a;
            if (rtfVar.j() == 0) {
                return "";
            }
            return new String(rtfVar.b, 0, rtfVar.j(), charset);
        }
        return new String((byte[]) obj2, yuf.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final mvf zzd() {
        if (this.a) {
            return new ywf(this);
        }
        return this;
    }

    @Override
    public final xuf zzg(int i) {
        List list = this.b;
        if (i >= list.size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(list);
            return new kvf(arrayList);
        }
        ld8.h();
        return null;
    }

    @Override
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public kvf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public kvf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
