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

    public final uu5 b(Map.Entry entry) {
        m3 m3Var;
        Object key = entry.getKey();
        sp7 sp7Var = (sp7) this.e;
        List list = (List) ((Collection) entry.getValue());
        if (list instanceof RandomAccess) {
            m3Var = new m3(sp7Var, key, list, (m3) null);
        } else {
            m3Var = new m3(sp7Var, key, list, (m3) null);
        }
        return new uu5(key, m3Var);
    }

    @Override
    public final void clear() {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                sp7 sp7Var = (sp7) serializable;
                if (map == sp7Var.e) {
                    sp7Var.b();
                    return;
                }
                d3 d3Var = new d3(this);
                while (d3Var.hasNext()) {
                    d3Var.next();
                    d3Var.remove();
                }
                return;
            case 1:
                wr2 wr2Var = (wr2) map;
                wr2 wr2Var2 = ((nxf) serializable).c;
                if (wr2Var == wr2Var2) {
                    for (Collection collection : wr2Var2.values()) {
                        collection.clear();
                    }
                    wr2Var2.clear();
                    return;
                }
                d3 d3Var2 = new d3(this, (byte) 0);
                while (d3Var2.hasNext()) {
                    d3Var2.next();
                    d3Var2.remove();
                }
                return;
            default:
                wr2 wr2Var3 = (wr2) map;
                end endVar = (end) serializable;
                wr2 wr2Var4 = endVar.c;
                if (wr2Var3 == wr2Var4) {
                    for (Collection collection2 : wr2Var4.values()) {
                        collection2.clear();
                    }
                    wr2Var4.clear();
                    endVar.d = 0;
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
                wr2 wr2Var = (wr2) map;
                wr2Var.getClass();
                try {
                    return wr2Var.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    return false;
                }
            default:
                wr2 wr2Var2 = (wr2) map;
                wr2Var2.getClass();
                try {
                    return wr2Var2.containsKey(obj);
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
                pff pffVar = (pff) this.b;
                if (pffVar == null) {
                    pff pffVar2 = new pff(this);
                    this.b = pffVar2;
                    return pffVar2;
                }
                return pffVar;
            default:
                owf owfVar = (owf) this.b;
                if (owfVar == null) {
                    owf owfVar2 = new owf(this);
                    this.b = owfVar2;
                    return owfVar2;
                }
                return owfVar;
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
                if (this != obj && !((wr2) this.d).equals(obj)) {
                    return false;
                }
                return true;
            default:
                if (this != obj && !((wr2) this.d).equals(obj)) {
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
                sp7 sp7Var = (sp7) serializable;
                List list = (List) collection;
                if (list instanceof RandomAccess) {
                    m3Var = new m3(sp7Var, obj, list, (m3) null);
                } else {
                    m3Var = new m3(sp7Var, obj, list, (m3) null);
                }
                return m3Var;
            case 1:
                wr2 wr2Var = (wr2) map;
                wr2Var.getClass();
                try {
                    obj3 = wr2Var.get(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    obj3 = null;
                }
                Collection collection2 = (Collection) obj3;
                if (collection2 == null) {
                    return null;
                }
                nxf nxfVar = (nxf) serializable;
                List list2 = (List) collection2;
                if (list2 instanceof RandomAccess) {
                    m3Var2 = new m3(nxfVar, obj, list2, (m3) null);
                } else {
                    m3Var2 = new m3(nxfVar, obj, list2, (m3) null);
                }
                return m3Var2;
            default:
                wr2 wr2Var2 = (wr2) map;
                wr2Var2.getClass();
                try {
                    obj4 = wr2Var2.get(obj);
                } catch (ClassCastException | NullPointerException unused3) {
                    obj4 = null;
                }
                Collection collection3 = (Collection) obj4;
                if (collection3 == null) {
                    return null;
                }
                end endVar = (end) serializable;
                List list3 = (List) collection3;
                if (list3 instanceof RandomAccess) {
                    m3Var3 = new m3(endVar, obj, list3, (m3) null);
                } else {
                    m3Var3 = new m3(endVar, obj, list3, (m3) null);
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
                return ((wr2) this.d).hashCode();
            default:
                return ((wr2) this.d).hashCode();
        }
    }

    @Override
    public Set keySet() {
        byte b = this.a;
        Serializable serializable = this.e;
        switch (b) {
            case 0:
                return ((sp7) serializable).j();
            case 1:
                nxf nxfVar = (nxf) serializable;
                pff pffVar = nxfVar.a;
                if (pffVar == null) {
                    pff pffVar2 = new pff(nxfVar, nxfVar.c);
                    nxfVar.a = pffVar2;
                    return pffVar2;
                }
                return pffVar;
            default:
                end endVar = (end) serializable;
                ykd ykdVar = endVar.a;
                if (ykdVar == null) {
                    ykd ykdVar2 = new ykd(endVar, endVar.c);
                    endVar.a = ykdVar2;
                    return ykdVar2;
                }
                return ykdVar;
        }
    }

    @Override
    public final Object remove(Object obj) {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                sp7 sp7Var = (sp7) serializable;
                Collection collection = (Collection) map.remove(obj);
                if (collection == null) {
                    return null;
                }
                Collection m = sp7Var.m();
                m.addAll(collection);
                sp7Var.f -= collection.size();
                collection.clear();
                return m;
            case 1:
                Collection collection2 = (Collection) ((wr2) map).remove(obj);
                if (collection2 == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(3);
                arrayList.addAll(collection2);
                collection2.size();
                collection2.clear();
                return arrayList;
            default:
                end endVar = (end) serializable;
                Collection collection3 = (Collection) ((wr2) map).remove(obj);
                if (collection3 == null) {
                    return null;
                }
                ArrayList arrayList2 = new ArrayList(3);
                arrayList2.addAll(collection3);
                endVar.d -= collection3.size();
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
                return ((wr2) this.d).size();
            default:
                return ((wr2) this.d).size();
        }
    }

    @Override
    public final String toString() {
        switch (this.a) {
            case 0:
                return this.d.toString();
            case 1:
                return ((wr2) this.d).toString();
            default:
                return ((wr2) this.d).toString();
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
