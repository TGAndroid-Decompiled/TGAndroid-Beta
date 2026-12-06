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

    public final ts5 b(Map.Entry entry) {
        m3 m3Var;
        Object key = entry.getKey();
        yn7 yn7Var = (yn7) this.e;
        List list = (List) ((Collection) entry.getValue());
        if (list instanceof RandomAccess) {
            m3Var = new m3(yn7Var, key, list, (m3) null);
        } else {
            m3Var = new m3(yn7Var, key, list, (m3) null);
        }
        return new ts5(key, m3Var);
    }

    @Override
    public final void clear() {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                yn7 yn7Var = (yn7) serializable;
                if (map == yn7Var.e) {
                    yn7Var.b();
                    return;
                }
                d3 d3Var = new d3(this);
                while (d3Var.hasNext()) {
                    d3Var.next();
                    d3Var.remove();
                }
                return;
            case 1:
                gr2 gr2Var = (gr2) map;
                gr2 gr2Var2 = ((yuf) serializable).c;
                if (gr2Var == gr2Var2) {
                    for (Collection collection : gr2Var2.values()) {
                        collection.clear();
                    }
                    gr2Var2.clear();
                    return;
                }
                d3 d3Var2 = new d3(this, (byte) 0);
                while (d3Var2.hasNext()) {
                    d3Var2.next();
                    d3Var2.remove();
                }
                return;
            default:
                gr2 gr2Var3 = (gr2) map;
                okd okdVar = (okd) serializable;
                gr2 gr2Var4 = okdVar.c;
                if (gr2Var3 == gr2Var4) {
                    for (Collection collection2 : gr2Var4.values()) {
                        collection2.clear();
                    }
                    gr2Var4.clear();
                    okdVar.d = 0;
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
                gr2 gr2Var = (gr2) map;
                gr2Var.getClass();
                try {
                    return gr2Var.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    return false;
                }
            default:
                gr2 gr2Var2 = (gr2) map;
                gr2Var2.getClass();
                try {
                    return gr2Var2.containsKey(obj);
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
                adf adfVar = (adf) this.b;
                if (adfVar == null) {
                    adf adfVar2 = new adf(this);
                    this.b = adfVar2;
                    return adfVar2;
                }
                return adfVar;
            default:
                ytf ytfVar = (ytf) this.b;
                if (ytfVar == null) {
                    ytf ytfVar2 = new ytf(this);
                    this.b = ytfVar2;
                    return ytfVar2;
                }
                return ytfVar;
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
                if (this != obj && !((gr2) this.d).equals(obj)) {
                    return false;
                }
                return true;
            default:
                if (this != obj && !((gr2) this.d).equals(obj)) {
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
                yn7 yn7Var = (yn7) serializable;
                List list = (List) collection;
                if (list instanceof RandomAccess) {
                    m3Var = new m3(yn7Var, obj, list, (m3) null);
                } else {
                    m3Var = new m3(yn7Var, obj, list, (m3) null);
                }
                return m3Var;
            case 1:
                gr2 gr2Var = (gr2) map;
                gr2Var.getClass();
                try {
                    obj3 = gr2Var.get(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    obj3 = null;
                }
                Collection collection2 = (Collection) obj3;
                if (collection2 == null) {
                    return null;
                }
                yuf yufVar = (yuf) serializable;
                List list2 = (List) collection2;
                if (list2 instanceof RandomAccess) {
                    m3Var2 = new m3(yufVar, obj, list2, (m3) null);
                } else {
                    m3Var2 = new m3(yufVar, obj, list2, (m3) null);
                }
                return m3Var2;
            default:
                gr2 gr2Var2 = (gr2) map;
                gr2Var2.getClass();
                try {
                    obj4 = gr2Var2.get(obj);
                } catch (ClassCastException | NullPointerException unused3) {
                    obj4 = null;
                }
                Collection collection3 = (Collection) obj4;
                if (collection3 == null) {
                    return null;
                }
                okd okdVar = (okd) serializable;
                List list3 = (List) collection3;
                if (list3 instanceof RandomAccess) {
                    m3Var3 = new m3(okdVar, obj, list3, (m3) null);
                } else {
                    m3Var3 = new m3(okdVar, obj, list3, (m3) null);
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
                return ((gr2) this.d).hashCode();
            default:
                return ((gr2) this.d).hashCode();
        }
    }

    @Override
    public Set keySet() {
        byte b = this.a;
        Serializable serializable = this.e;
        switch (b) {
            case 0:
                return ((yn7) serializable).j();
            case 1:
                yuf yufVar = (yuf) serializable;
                adf adfVar = yufVar.a;
                if (adfVar == null) {
                    adf adfVar2 = new adf(yufVar, yufVar.c);
                    yufVar.a = adfVar2;
                    return adfVar2;
                }
                return adfVar;
            default:
                okd okdVar = (okd) serializable;
                iid iidVar = okdVar.a;
                if (iidVar == null) {
                    iid iidVar2 = new iid(okdVar, okdVar.c);
                    okdVar.a = iidVar2;
                    return iidVar2;
                }
                return iidVar;
        }
    }

    @Override
    public final Object remove(Object obj) {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                yn7 yn7Var = (yn7) serializable;
                Collection collection = (Collection) map.remove(obj);
                if (collection == null) {
                    return null;
                }
                Collection m = yn7Var.m();
                m.addAll(collection);
                yn7Var.f -= collection.size();
                collection.clear();
                return m;
            case 1:
                Collection collection2 = (Collection) ((gr2) map).remove(obj);
                if (collection2 == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(3);
                arrayList.addAll(collection2);
                collection2.size();
                collection2.clear();
                return arrayList;
            default:
                okd okdVar = (okd) serializable;
                Collection collection3 = (Collection) ((gr2) map).remove(obj);
                if (collection3 == null) {
                    return null;
                }
                ArrayList arrayList2 = new ArrayList(3);
                arrayList2.addAll(collection3);
                okdVar.d -= collection3.size();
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
                return ((gr2) this.d).size();
            default:
                return ((gr2) this.d).size();
        }
    }

    @Override
    public final String toString() {
        switch (this.a) {
            case 0:
                return this.d.toString();
            case 1:
                return ((gr2) this.d).toString();
            default:
                return ((gr2) this.d).toString();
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
