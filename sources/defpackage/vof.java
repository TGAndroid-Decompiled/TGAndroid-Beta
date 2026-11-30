package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public final class vof extends qmf implements RandomAccess, xof {
    public final List b;

    static {
        new vof();
    }

    public vof(int i) {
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
        if (collection instanceof xof) {
            collection = ((xof) collection).zzh();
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
        if (obj instanceof cnf) {
            cnf cnfVar = (cnf) obj;
            Charset charset = jof.a;
            if (cnfVar.j() == 0) {
                str = "";
            } else {
                str = new String(cnfVar.b, 0, cnfVar.j(), charset);
            }
            int j = cnfVar.j();
            byte[] bArr = cnfVar.b;
            nqf.a.getClass();
            if (tkd.b(j, bArr)) {
                list.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, jof.a);
        tkd tkdVar = nqf.a;
        int length = bArr2.length;
        tkdVar.getClass();
        if (tkd.b(length, bArr2)) {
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
        if (remove instanceof cnf) {
            cnf cnfVar = (cnf) remove;
            Charset charset = jof.a;
            if (cnfVar.j() == 0) {
                return "";
            }
            return new String(cnfVar.b, 0, cnfVar.j(), charset);
        }
        return new String((byte[]) remove, jof.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof cnf) {
            cnf cnfVar = (cnf) obj2;
            Charset charset = jof.a;
            if (cnfVar.j() == 0) {
                return "";
            }
            return new String(cnfVar.b, 0, cnfVar.j(), charset);
        }
        return new String((byte[]) obj2, jof.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final xof zzd() {
        if (this.a) {
            return new jqf(this);
        }
        return this;
    }

    @Override
    public final iof zzg(int i) {
        List list = this.b;
        if (i >= list.size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(list);
            return new vof(arrayList);
        }
        vd8.d();
        return null;
    }

    @Override
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public vof(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public vof() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
