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
public class e3 extends AbstractMap {
    public final byte a;
    public transient AbstractSet b;
    public transient AbstractCollection c;
    public final transient Map d;
    public final Serializable e;

    public e3(Serializable serializable, Map map, byte b) {
        this.a = b;
        this.e = serializable;
        this.d = map;
    }

    public final jr5 b(Map.Entry entry) {
        m3 m3Var;
        Object key = entry.getKey();
        rm7 rm7Var = (rm7) this.e;
        List list = (List) ((Collection) entry.getValue());
        if (list instanceof RandomAccess) {
            m3Var = new m3(rm7Var, key, list, (m3) null);
        } else {
            m3Var = new m3(rm7Var, key, list, (m3) null);
        }
        return new jr5(key, m3Var);
    }

    @Override
    public final void clear() {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                rm7 rm7Var = (rm7) serializable;
                if (map == rm7Var.e) {
                    rm7Var.b();
                    return;
                }
                d3 d3Var = new d3(this);
                while (d3Var.hasNext()) {
                    d3Var.next();
                    d3Var.remove();
                }
                return;
            case 1:
                oq2 oq2Var = (oq2) map;
                oq2 oq2Var2 = ((dsf) serializable).c;
                if (oq2Var == oq2Var2) {
                    for (Collection collection : oq2Var2.values()) {
                        collection.clear();
                    }
                    oq2Var2.clear();
                    return;
                }
                d3 d3Var2 = new d3(this, (byte) 0);
                while (d3Var2.hasNext()) {
                    d3Var2.next();
                    d3Var2.remove();
                }
                return;
            default:
                oq2 oq2Var3 = (oq2) map;
                vhd vhdVar = (vhd) serializable;
                oq2 oq2Var4 = vhdVar.c;
                if (oq2Var3 == oq2Var4) {
                    for (Collection collection2 : oq2Var4.values()) {
                        collection2.clear();
                    }
                    oq2Var4.clear();
                    vhdVar.d = 0;
                    return;
                }
                d3 d3Var3 = new d3(this, (char) 0);
                while (d3Var3.hasNext()) {
                    d3Var3.next();
                    d3Var3.remove();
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
                oq2 oq2Var = (oq2) map;
                oq2Var.getClass();
                try {
                    return oq2Var.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    return false;
                }
            default:
                oq2 oq2Var2 = (oq2) map;
                oq2Var2.getClass();
                try {
                    return oq2Var2.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused3) {
                    return false;
                }
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                c3 c3Var = (c3) this.b;
                if (c3Var == null) {
                    c3 c3Var2 = new c3(this, (byte) 0);
                    this.b = c3Var2;
                    return c3Var2;
                }
                return c3Var;
            case 1:
                gaf gafVar = (gaf) this.b;
                if (gafVar == null) {
                    gaf gafVar2 = new gaf(this);
                    this.b = gafVar2;
                    return gafVar2;
                }
                return gafVar;
            default:
                erf erfVar = (erf) this.b;
                if (erfVar == null) {
                    erf erfVar2 = new erf(this);
                    this.b = erfVar2;
                    return erfVar2;
                }
                return erfVar;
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
                if (this != obj && !((oq2) this.d).equals(obj)) {
                    return false;
                }
                return true;
            default:
                if (this != obj && !((oq2) this.d).equals(obj)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final Object get(Object obj) {
        Object obj2;
        m3 m3Var;
        Object obj3;
        m3 m3Var2;
        Object obj4;
        m3 m3Var3;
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
                rm7 rm7Var = (rm7) serializable;
                List list = (List) collection;
                if (list instanceof RandomAccess) {
                    m3Var = new m3(rm7Var, obj, list, (m3) null);
                } else {
                    m3Var = new m3(rm7Var, obj, list, (m3) null);
                }
                return m3Var;
            case 1:
                oq2 oq2Var = (oq2) map;
                oq2Var.getClass();
                try {
                    obj3 = oq2Var.get(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    obj3 = null;
                }
                Collection collection2 = (Collection) obj3;
                if (collection2 == null) {
                    return null;
                }
                dsf dsfVar = (dsf) serializable;
                List list2 = (List) collection2;
                if (list2 instanceof RandomAccess) {
                    m3Var2 = new m3(dsfVar, obj, list2, (m3) null);
                } else {
                    m3Var2 = new m3(dsfVar, obj, list2, (m3) null);
                }
                return m3Var2;
            default:
                oq2 oq2Var2 = (oq2) map;
                oq2Var2.getClass();
                try {
                    obj4 = oq2Var2.get(obj);
                } catch (ClassCastException | NullPointerException unused3) {
                    obj4 = null;
                }
                Collection collection3 = (Collection) obj4;
                if (collection3 == null) {
                    return null;
                }
                vhd vhdVar = (vhd) serializable;
                List list3 = (List) collection3;
                if (list3 instanceof RandomAccess) {
                    m3Var3 = new m3(vhdVar, obj, list3, (m3) null);
                } else {
                    m3Var3 = new m3(vhdVar, obj, list3, (m3) null);
                }
                return m3Var3;
        }
    }

    @Override
    public final int hashCode() {
        switch (this.a) {
            case 0:
                return this.d.hashCode();
            case 1:
                return ((oq2) this.d).hashCode();
            default:
                return ((oq2) this.d).hashCode();
        }
    }

    @Override
    public Set keySet() {
        byte b = this.a;
        Serializable serializable = this.e;
        switch (b) {
            case 0:
                return ((rm7) serializable).j();
            case 1:
                dsf dsfVar = (dsf) serializable;
                gaf gafVar = dsfVar.a;
                if (gafVar == null) {
                    gaf gafVar2 = new gaf(dsfVar, dsfVar.c);
                    dsfVar.a = gafVar2;
                    return gafVar2;
                }
                return gafVar;
            default:
                vhd vhdVar = (vhd) serializable;
                pfd pfdVar = vhdVar.a;
                if (pfdVar == null) {
                    pfd pfdVar2 = new pfd(vhdVar, vhdVar.c);
                    vhdVar.a = pfdVar2;
                    return pfdVar2;
                }
                return pfdVar;
        }
    }

    @Override
    public final Object remove(Object obj) {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                rm7 rm7Var = (rm7) serializable;
                Collection collection = (Collection) map.remove(obj);
                if (collection == null) {
                    return null;
                }
                Collection m = rm7Var.m();
                m.addAll(collection);
                rm7Var.f -= collection.size();
                collection.clear();
                return m;
            case 1:
                Collection collection2 = (Collection) ((oq2) map).remove(obj);
                if (collection2 == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(3);
                arrayList.addAll(collection2);
                collection2.size();
                collection2.clear();
                return arrayList;
            default:
                vhd vhdVar = (vhd) serializable;
                Collection collection3 = (Collection) ((oq2) map).remove(obj);
                if (collection3 == null) {
                    return null;
                }
                ArrayList arrayList2 = new ArrayList(3);
                arrayList2.addAll(collection3);
                vhdVar.d -= collection3.size();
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
                return ((oq2) this.d).size();
            default:
                return ((oq2) this.d).size();
        }
    }

    @Override
    public final String toString() {
        switch (this.a) {
            case 0:
                return this.d.toString();
            case 1:
                return ((oq2) this.d).toString();
            default:
                return ((oq2) this.d).toString();
        }
    }

    @Override
    public final Collection values() {
        switch (this.a) {
            case 0:
                q3 q3Var = (q3) this.c;
                if (q3Var == null) {
                    q3 q3Var2 = new q3((AbstractMap) this, (byte) 3);
                    this.c = q3Var2;
                    return q3Var2;
                }
                return q3Var;
            case 1:
                q3 q3Var3 = (q3) this.c;
                if (q3Var3 == null) {
                    q3 q3Var4 = new q3((AbstractMap) this, (byte) 6);
                    this.c = q3Var4;
                    return q3Var4;
                }
                return q3Var3;
            default:
                q3 q3Var5 = (q3) this.c;
                if (q3Var5 == null) {
                    q3 q3Var6 = new q3((AbstractMap) this, (byte) 7);
                    this.c = q3Var6;
                    return q3Var6;
                }
                return q3Var5;
        }
    }
}
