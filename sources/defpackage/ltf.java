package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public final class ltf extends grf implements RandomAccess, ntf {
    public final List b;

    static {
        new ltf();
    }

    public ltf(int i) {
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
        if (collection instanceof ntf) {
            collection = ((ntf) collection).zzh();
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
        if (obj instanceof srf) {
            srf srfVar = (srf) obj;
            Charset charset = zsf.a;
            if (srfVar.j() == 0) {
                str = "";
            } else {
                str = new String(srfVar.b, 0, srfVar.j(), charset);
            }
            int j = srfVar.j();
            byte[] bArr = srfVar.b;
            evf.a.getClass();
            if (kpd.b(j, bArr)) {
                list.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, zsf.a);
        kpd kpdVar = evf.a;
        int length = bArr2.length;
        kpdVar.getClass();
        if (kpd.b(length, bArr2)) {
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
        if (remove instanceof srf) {
            srf srfVar = (srf) remove;
            Charset charset = zsf.a;
            if (srfVar.j() == 0) {
                return "";
            }
            return new String(srfVar.b, 0, srfVar.j(), charset);
        }
        return new String((byte[]) remove, zsf.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof srf) {
            srf srfVar = (srf) obj2;
            Charset charset = zsf.a;
            if (srfVar.j() == 0) {
                return "";
            }
            return new String(srfVar.b, 0, srfVar.j(), charset);
        }
        return new String((byte[]) obj2, zsf.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final ntf zzd() {
        if (this.a) {
            return new zuf(this);
        }
        return this;
    }

    @Override
    public final ysf zzg(int i) {
        List list = this.b;
        if (i >= list.size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(list);
            return new ltf(arrayList);
        }
        mc8.i();
        return null;
    }

    @Override
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public ltf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public ltf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
