package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public final class jrh extends dph implements RandomAccess, lrh {
    public final List b;

    static {
        new jrh();
    }

    public jrh(int i) {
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
        if (collection instanceof lrh) {
            collection = ((lrh) collection).zzh();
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
        if (obj instanceof pph) {
            pph pphVar = (pph) obj;
            Charset charset = xqh.a;
            if (pphVar.h() == 0) {
                str = "";
            } else {
                str = new String(pphVar.b, 0, pphVar.h(), charset);
            }
            int h = pphVar.h();
            byte[] bArr = pphVar.b;
            bth.a.getClass();
            if (gff.b(h, bArr)) {
                list.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, xqh.a);
        gff gffVar = bth.a;
        int length = bArr2.length;
        gffVar.getClass();
        if (gff.b(length, bArr2)) {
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
        if (remove instanceof pph) {
            pph pphVar = (pph) remove;
            Charset charset = xqh.a;
            if (pphVar.h() == 0) {
                return "";
            }
            return new String(pphVar.b, 0, pphVar.h(), charset);
        }
        return new String((byte[]) remove, xqh.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof pph) {
            pph pphVar = (pph) obj2;
            Charset charset = xqh.a;
            if (pphVar.h() == 0) {
                return "";
            }
            return new String(pphVar.b, 0, pphVar.h(), charset);
        }
        return new String((byte[]) obj2, xqh.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final lrh zzd() {
        if (this.a) {
            return new xsh(this);
        }
        return this;
    }

    @Override
    public final wqh zzg(int i) {
        List list = this.b;
        if (i >= list.size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(list);
            return new jrh(arrayList);
        }
        lf8.d();
        return null;
    }

    @Override
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public jrh(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public jrh() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
