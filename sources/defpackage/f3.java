package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
public class f3 extends AbstractMap {
    public final byte a;
    public transient AbstractSet b;
    public transient AbstractCollection c;
    public final transient Map d;
    public final Serializable e;

    public f3(Serializable serializable, Map map, byte b) {
        this.a = b;
        this.e = serializable;
        this.d = map;
    }

    public final AbstractMap.SimpleImmutableEntry b(Map.Entry entry) {
        n3 n3Var;
        Object key = entry.getKey();
        a3 a3Var = (a3) this.e;
        List list = (List) ((Collection) entry.getValue());
        if (list instanceof RandomAccess) {
            n3Var = new n3(a3Var, key, list, (n3) null);
        } else {
            n3Var = new n3(a3Var, key, list, (n3) null);
        }
        return new AbstractMap.SimpleImmutableEntry(key, n3Var);
    }

    @Override
    public final void clear() {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                a3 a3Var = (a3) serializable;
                if (map == a3Var.e) {
                    a3Var.b();
                    return;
                }
                e3 e3Var = new e3(this);
                while (e3Var.hasNext()) {
                    e3Var.next();
                    e3Var.remove();
                }
                return;
            case 1:
                sp2 sp2Var = (sp2) map;
                sp2 sp2Var2 = ((avi) serializable).c;
                if (sp2Var == sp2Var2) {
                    for (Collection collection : sp2Var2.values()) {
                        collection.clear();
                    }
                    sp2Var2.clear();
                    return;
                }
                e3 e3Var2 = new e3(this, (byte) 0);
                while (e3Var2.hasNext()) {
                    e3Var2.next();
                    e3Var2.remove();
                }
                return;
            default:
                sp2 sp2Var3 = (sp2) map;
                blg blgVar = (blg) serializable;
                sp2 sp2Var4 = blgVar.c;
                if (sp2Var3 == sp2Var4) {
                    for (Collection collection2 : sp2Var4.values()) {
                        collection2.clear();
                    }
                    sp2Var4.clear();
                    blgVar.d = 0;
                    return;
                }
                e3 e3Var3 = new e3(this, (char) 0);
                while (e3Var3.hasNext()) {
                    e3Var3.next();
                    e3Var3.remove();
                }
                return;
        }
    }

    @Override
    public final boolean containsKey(Object obj) {
        byte b = this.a;
        Map map = this.d;
        switch (b) {
            case 0:
                map.getClass();
                try {
                    return map.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            case 1:
                sp2 sp2Var = (sp2) map;
                sp2Var.getClass();
                try {
                    return sp2Var.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    return false;
                }
            default:
                sp2 sp2Var2 = (sp2) map;
                sp2Var2.getClass();
                try {
                    return sp2Var2.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused3) {
                    return false;
                }
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                d3 d3Var = (d3) this.b;
                if (d3Var == null) {
                    d3 d3Var2 = new d3(this, (byte) 0);
                    this.b = d3Var2;
                    return d3Var2;
                }
                return d3Var;
            case 1:
                fdi fdiVar = (fdi) this.b;
                if (fdiVar == null) {
                    fdi fdiVar2 = new fdi(this);
                    this.b = fdiVar2;
                    return fdiVar2;
                }
                return fdiVar;
            default:
                bui buiVar = (bui) this.b;
                if (buiVar == null) {
                    bui buiVar2 = new bui(this);
                    this.b = buiVar2;
                    return buiVar2;
                }
                return buiVar;
        }
    }

    @Override
    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                if (this != obj && !this.d.equals(obj)) {
                    return false;
                }
                return true;
            case 1:
                if (this != obj && !((sp2) this.d).equals(obj)) {
                    return false;
                }
                return true;
            default:
                if (this != obj && !((sp2) this.d).equals(obj)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final Object get(Object obj) {
        Object obj2;
        n3 n3Var;
        Object obj3;
        n3 n3Var2;
        Object obj4;
        n3 n3Var3;
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                map.getClass();
                try {
                    obj2 = map.get(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    obj2 = null;
                }
                Collection collection = (Collection) obj2;
                if (collection == null) {
                    return null;
                }
                a3 a3Var = (a3) serializable;
                List list = (List) collection;
                if (list instanceof RandomAccess) {
                    n3Var = new n3(a3Var, obj, list, (n3) null);
                } else {
                    n3Var = new n3(a3Var, obj, list, (n3) null);
                }
                return n3Var;
            case 1:
                sp2 sp2Var = (sp2) map;
                sp2Var.getClass();
                try {
                    obj3 = sp2Var.get(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    obj3 = null;
                }
                Collection collection2 = (Collection) obj3;
                if (collection2 == null) {
                    return null;
                }
                avi aviVar = (avi) serializable;
                List list2 = (List) collection2;
                if (list2 instanceof RandomAccess) {
                    n3Var2 = new n3(aviVar, obj, list2, (n3) null);
                } else {
                    n3Var2 = new n3(aviVar, obj, list2, (n3) null);
                }
                return n3Var2;
            default:
                sp2 sp2Var2 = (sp2) map;
                sp2Var2.getClass();
                try {
                    obj4 = sp2Var2.get(obj);
                } catch (ClassCastException | NullPointerException unused3) {
                    obj4 = null;
                }
                Collection collection3 = (Collection) obj4;
                if (collection3 == null) {
                    return null;
                }
                blg blgVar = (blg) serializable;
                List list3 = (List) collection3;
                if (list3 instanceof RandomAccess) {
                    n3Var3 = new n3(blgVar, obj, list3, (n3) null);
                } else {
                    n3Var3 = new n3(blgVar, obj, list3, (n3) null);
                }
                return n3Var3;
        }
    }

    @Override
    public final int hashCode() {
        switch (this.a) {
            case 0:
                return this.d.hashCode();
            case 1:
                return ((sp2) this.d).hashCode();
            default:
                return ((sp2) this.d).hashCode();
        }
    }

    @Override
    public Set keySet() {
        byte b = this.a;
        Serializable serializable = this.e;
        switch (b) {
            case 0:
                return ((a3) serializable).j();
            case 1:
                avi aviVar = (avi) serializable;
                fdi fdiVar = aviVar.a;
                if (fdiVar == null) {
                    fdi fdiVar2 = new fdi(aviVar, aviVar.c);
                    aviVar.a = fdiVar2;
                    return fdiVar2;
                }
                return fdiVar;
            default:
                blg blgVar = (blg) serializable;
                yig yigVar = blgVar.a;
                if (yigVar == null) {
                    yig yigVar2 = new yig(blgVar, blgVar.c);
                    blgVar.a = yigVar2;
                    return yigVar2;
                }
                return yigVar;
        }
    }

    @Override
    public final Object remove(Object obj) {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                a3 a3Var = (a3) serializable;
                Collection collection = (Collection) map.remove(obj);
                if (collection == null) {
                    return null;
                }
                Collection m = a3Var.m();
                m.addAll(collection);
                a3Var.f -= collection.size();
                collection.clear();
                return m;
            case 1:
                Collection collection2 = (Collection) ((sp2) map).remove(obj);
                if (collection2 == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(3);
                arrayList.addAll(collection2);
                collection2.size();
                collection2.clear();
                return arrayList;
            default:
                blg blgVar = (blg) serializable;
                Collection collection3 = (Collection) ((sp2) map).remove(obj);
                if (collection3 == null) {
                    return null;
                }
                ArrayList arrayList2 = new ArrayList(3);
                arrayList2.addAll(collection3);
                blgVar.d -= collection3.size();
                collection3.clear();
                return arrayList2;
        }
    }

    @Override
    public final int size() {
        switch (this.a) {
            case 0:
                return this.d.size();
            case 1:
                return ((sp2) this.d).size();
            default:
                return ((sp2) this.d).size();
        }
    }

    @Override
    public final String toString() {
        switch (this.a) {
            case 0:
                return this.d.toString();
            case 1:
                return ((sp2) this.d).toString();
            default:
                return ((sp2) this.d).toString();
        }
    }

    @Override
    public final Collection values() {
        switch (this.a) {
            case 0:
                r3 r3Var = (r3) this.c;
                if (r3Var == null) {
                    r3 r3Var2 = new r3((AbstractMap) this, (byte) 3);
                    this.c = r3Var2;
                    return r3Var2;
                }
                return r3Var;
            case 1:
                r3 r3Var3 = (r3) this.c;
                if (r3Var3 == null) {
                    r3 r3Var4 = new r3((AbstractMap) this, (byte) 6);
                    this.c = r3Var4;
                    return r3Var4;
                }
                return r3Var3;
            default:
                r3 r3Var5 = (r3) this.c;
                if (r3Var5 == null) {
                    r3 r3Var6 = new r3((AbstractMap) this, (byte) 7);
                    this.c = r3Var6;
                    return r3Var6;
                }
                return r3Var5;
        }
    }
}
