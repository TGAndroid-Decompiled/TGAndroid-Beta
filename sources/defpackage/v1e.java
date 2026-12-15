package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class v1e extends xpd implements g2e, RandomAccess {
    public final ArrayList b;

    static {
        new v1e(10).a = false;
    }

    public v1e(int i) {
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
        if (collection instanceof g2e) {
            collection = ((g2e) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override
    public final e0e f(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new v1e(arrayList2);
        }
        id8.h();
        return null;
    }

    @Override
    public final g2e g() {
        if (this.a) {
            return new vee(this);
        }
        return this;
    }

    @Override
    public final java.lang.Object get(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1e.get(int):java.lang.Object");
    }

    @Override
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof wsd) {
            wsd wsdVar = (wsd) remove;
            Charset charset = wyd.a;
            if (wsdVar.size() == 0) {
                return "";
            }
            return new String(wsdVar.b, wsdVar.h(), wsdVar.size(), charset);
        }
        return new String((byte[]) remove, wyd.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof wsd) {
            wsd wsdVar = (wsd) obj2;
            Charset charset = wyd.a;
            if (wsdVar.size() == 0) {
                return "";
            }
            return new String(wsdVar.b, wsdVar.h(), wsdVar.size(), charset);
        }
        return new String((byte[]) obj2, wyd.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    public v1e(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
