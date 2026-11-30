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

    public final jp5 b(Map.Entry entry) {
        m3 m3Var;
        Object key = entry.getKey();
        pk7 pk7Var = (pk7) this.e;
        List list = (List) ((Collection) entry.getValue());
        if (list instanceof RandomAccess) {
            m3Var = new m3(pk7Var, key, list, (m3) null);
        } else {
            m3Var = new m3(pk7Var, key, list, (m3) null);
        }
        return new jp5(key, m3Var);
    }

    @Override
    public final void clear() {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                pk7 pk7Var = (pk7) serializable;
                if (map == pk7Var.e) {
                    pk7Var.b();
                    return;
                }
                d3 d3Var = new d3(this);
                while (d3Var.hasNext()) {
                    d3Var.next();
                    d3Var.remove();
                }
                return;
            case 1:
                up2 up2Var = (up2) map;
                up2 up2Var2 = ((ipf) serializable).c;
                if (up2Var == up2Var2) {
                    for (Collection collection : up2Var2.values()) {
                        collection.clear();
                    }
                    up2Var2.clear();
                    return;
                }
                d3 d3Var2 = new d3(this, (byte) 0);
                while (d3Var2.hasNext()) {
                    d3Var2.next();
                    d3Var2.remove();
                }
                return;
            default:
                up2 up2Var3 = (up2) map;
                zed zedVar = (zed) serializable;
                up2 up2Var4 = zedVar.c;
                if (up2Var3 == up2Var4) {
                    for (Collection collection2 : up2Var4.values()) {
                        collection2.clear();
                    }
                    up2Var4.clear();
                    zedVar.d = 0;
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
                up2 up2Var = (up2) map;
                up2Var.getClass();
                try {
                    return up2Var.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    return false;
                }
            default:
                up2 up2Var2 = (up2) map;
                up2Var2.getClass();
                try {
                    return up2Var2.containsKey(obj);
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
                l7f l7fVar = (l7f) this.b;
                if (l7fVar == null) {
                    l7f l7fVar2 = new l7f(this);
                    this.b = l7fVar2;
                    return l7fVar2;
                }
                return l7fVar;
            default:
                jof jofVar = (jof) this.b;
                if (jofVar == null) {
                    jof jofVar2 = new jof(this);
                    this.b = jofVar2;
                    return jofVar2;
                }
                return jofVar;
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
                if (this != obj && !((up2) this.d).equals(obj)) {
                    return false;
                }
                return true;
            default:
                if (this != obj && !((up2) this.d).equals(obj)) {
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
                pk7 pk7Var = (pk7) serializable;
                List list = (List) collection;
                if (list instanceof RandomAccess) {
                    m3Var = new m3(pk7Var, obj, list, (m3) null);
                } else {
                    m3Var = new m3(pk7Var, obj, list, (m3) null);
                }
                return m3Var;
            case 1:
                up2 up2Var = (up2) map;
                up2Var.getClass();
                try {
                    obj3 = up2Var.get(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    obj3 = null;
                }
                Collection collection2 = (Collection) obj3;
                if (collection2 == null) {
                    return null;
                }
                ipf ipfVar = (ipf) serializable;
                List list2 = (List) collection2;
                if (list2 instanceof RandomAccess) {
                    m3Var2 = new m3(ipfVar, obj, list2, (m3) null);
                } else {
                    m3Var2 = new m3(ipfVar, obj, list2, (m3) null);
                }
                return m3Var2;
            default:
                up2 up2Var2 = (up2) map;
                up2Var2.getClass();
                try {
                    obj4 = up2Var2.get(obj);
                } catch (ClassCastException | NullPointerException unused3) {
                    obj4 = null;
                }
                Collection collection3 = (Collection) obj4;
                if (collection3 == null) {
                    return null;
                }
                zed zedVar = (zed) serializable;
                List list3 = (List) collection3;
                if (list3 instanceof RandomAccess) {
                    m3Var3 = new m3(zedVar, obj, list3, (m3) null);
                } else {
                    m3Var3 = new m3(zedVar, obj, list3, (m3) null);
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
                return ((up2) this.d).hashCode();
            default:
                return ((up2) this.d).hashCode();
        }
    }

    @Override
    public Set keySet() {
        byte b = this.a;
        Serializable serializable = this.e;
        switch (b) {
            case 0:
                return ((pk7) serializable).j();
            case 1:
                ipf ipfVar = (ipf) serializable;
                l7f l7fVar = ipfVar.a;
                if (l7fVar == null) {
                    l7f l7fVar2 = new l7f(ipfVar, ipfVar.c);
                    ipfVar.a = l7fVar2;
                    return l7fVar2;
                }
                return l7fVar;
            default:
                zed zedVar = (zed) serializable;
                tcd tcdVar = zedVar.a;
                if (tcdVar == null) {
                    tcd tcdVar2 = new tcd(zedVar, zedVar.c);
                    zedVar.a = tcdVar2;
                    return tcdVar2;
                }
                return tcdVar;
        }
    }

    @Override
    public final Object remove(Object obj) {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                pk7 pk7Var = (pk7) serializable;
                Collection collection = (Collection) map.remove(obj);
                if (collection == null) {
                    return null;
                }
                Collection m = pk7Var.m();
                m.addAll(collection);
                pk7Var.f -= collection.size();
                collection.clear();
                return m;
            case 1:
                Collection collection2 = (Collection) ((up2) map).remove(obj);
                if (collection2 == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(3);
                arrayList.addAll(collection2);
                collection2.size();
                collection2.clear();
                return arrayList;
            default:
                zed zedVar = (zed) serializable;
                Collection collection3 = (Collection) ((up2) map).remove(obj);
                if (collection3 == null) {
                    return null;
                }
                ArrayList arrayList2 = new ArrayList(3);
                arrayList2.addAll(collection3);
                zedVar.d -= collection3.size();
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
                return ((up2) this.d).size();
            default:
                return ((up2) this.d).size();
        }
    }

    @Override
    public final String toString() {
        switch (this.a) {
            case 0:
                return this.d.toString();
            case 1:
                return ((up2) this.d).toString();
            default:
                return ((up2) this.d).toString();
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
