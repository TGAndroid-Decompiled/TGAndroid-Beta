package defpackage;

import j$.util.Map;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
public abstract class a0e implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public a0e(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a0e.b(java.util.Set):void");
    }

    @Override
    public final void clear() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override
    public final Object compute(Object obj, BiFunction biFunction) {
        byte b = this.a;
        return Map.CC.$default$compute(this, obj, biFunction);
    }

    @Override
    public final Object computeIfAbsent(Object obj, Function function) {
        byte b = this.a;
        return Map.CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        byte b = this.a;
        return Map.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override
    public final boolean containsKey(Object obj) {
        switch (this.a) {
            case 0:
                if (get(obj) != null) {
                    return true;
                }
                return false;
            case 1:
                if (get(obj) != null) {
                    return true;
                }
                return false;
            case 2:
                if (get(obj) != null) {
                    return true;
                }
                return false;
            case 3:
                if (get(obj) != null) {
                    return true;
                }
                return false;
            case 4:
                if (get(obj) != null) {
                    return true;
                }
                return false;
            case 5:
                if (get(obj) != null) {
                    return true;
                }
                return false;
            default:
                if (get(obj) != null) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final boolean containsValue(Object obj) {
        switch (this.a) {
            case 0:
                m1e m1eVar = (m1e) this.d;
                if (m1eVar == null) {
                    p1e p1eVar = (p1e) this;
                    m1e m1eVar2 = new m1e(1, p1eVar.h, p1eVar.f);
                    this.d = m1eVar2;
                    m1eVar = m1eVar2;
                }
                return m1eVar.contains(obj);
            case 1:
                a7e a7eVar = (a7e) this.d;
                if (a7eVar == null) {
                    a7e a7eVar2 = new a7e(1, ((d7e) this).e);
                    this.d = a7eVar2;
                    a7eVar = a7eVar2;
                }
                return a7eVar.contains(obj);
            case 2:
                r8e r8eVar = (r8e) this.d;
                if (r8eVar == null) {
                    r8e r8eVar2 = new r8e(1, ((x8e) this).e);
                    this.d = r8eVar2;
                    r8eVar = r8eVar2;
                }
                return r8eVar.contains(obj);
            case 3:
                bbe bbeVar = (bbe) this.d;
                if (bbeVar == null) {
                    hbe hbeVar = (hbe) this;
                    bbe bbeVar2 = new bbe(1, hbeVar.h, hbeVar.f);
                    this.d = bbeVar2;
                    bbeVar = bbeVar2;
                }
                return bbeVar.contains(obj);
            case 4:
                ize izeVar = (ize) this.d;
                if (izeVar == null) {
                    oze ozeVar = (oze) this;
                    ize izeVar2 = new ize(1, ozeVar.h, ozeVar.f);
                    this.d = izeVar2;
                    izeVar = izeVar2;
                }
                return izeVar.contains(obj);
            case 5:
                fag fagVar = (fag) this.d;
                if (fagVar == null) {
                    fag fagVar2 = new fag(1, ((mag) this).e);
                    this.d = fagVar2;
                    fagVar = fagVar2;
                }
                return fagVar.contains(obj);
            default:
                qyd qydVar = (qyd) this.d;
                if (qydVar == null) {
                    qyd qydVar2 = new qyd(1, ((zyd) this).e);
                    this.d = qydVar2;
                    qydVar = qydVar2;
                }
                return qydVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                g1e g1eVar = (g1e) this.b;
                if (g1eVar == null) {
                    p1e p1eVar = (p1e) this;
                    g1e g1eVar2 = new g1e(p1eVar, p1eVar.f, p1eVar.h);
                    this.b = g1eVar2;
                    return g1eVar2;
                }
                return g1eVar;
            case 1:
                t6e t6eVar = (t6e) this.b;
                if (t6eVar == null) {
                    d7e d7eVar = (d7e) this;
                    t6e t6eVar2 = new t6e(d7eVar, d7eVar.e);
                    this.b = t6eVar2;
                    return t6eVar2;
                }
                return t6eVar;
            case 2:
                i8e i8eVar = (i8e) this.b;
                if (i8eVar == null) {
                    x8e x8eVar = (x8e) this;
                    i8e i8eVar2 = new i8e(x8eVar, x8eVar.e);
                    this.b = i8eVar2;
                    return i8eVar2;
                }
                return i8eVar;
            case 3:
                sae saeVar = (sae) this.b;
                if (saeVar == null) {
                    hbe hbeVar = (hbe) this;
                    sae saeVar2 = new sae(hbeVar, hbeVar.f, hbeVar.h);
                    this.b = saeVar2;
                    return saeVar2;
                }
                return saeVar;
            case 4:
                kye kyeVar = (kye) this.b;
                if (kyeVar == null) {
                    oze ozeVar = (oze) this;
                    kye kyeVar2 = new kye(ozeVar, ozeVar.f, ozeVar.h);
                    this.b = kyeVar2;
                    return kyeVar2;
                }
                return kyeVar;
            case 5:
                h9g h9gVar = (h9g) this.b;
                if (h9gVar == null) {
                    mag magVar = (mag) this;
                    h9g h9gVar2 = new h9g(magVar, magVar.e);
                    this.b = h9gVar2;
                    return h9gVar2;
                }
                return h9gVar;
            default:
                ayd aydVar = (ayd) this.b;
                if (aydVar == null) {
                    zyd zydVar = (zyd) this;
                    ayd aydVar2 = new ayd(zydVar, zydVar.e);
                    this.b = aydVar2;
                    return aydVar2;
                }
                return aydVar;
        }
    }

    @Override
    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof java.util.Map)) {
                    return false;
                }
                return entrySet().equals(((java.util.Map) obj).entrySet());
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof java.util.Map)) {
                    return false;
                }
                return entrySet().equals(((java.util.Map) obj).entrySet());
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof java.util.Map)) {
                    return false;
                }
                return entrySet().equals(((java.util.Map) obj).entrySet());
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof java.util.Map)) {
                    return false;
                }
                return entrySet().equals(((java.util.Map) obj).entrySet());
            case 4:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof java.util.Map)) {
                    return false;
                }
                return entrySet().equals(((java.util.Map) obj).entrySet());
            case 5:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof java.util.Map)) {
                    return false;
                }
                return entrySet().equals(((java.util.Map) obj).entrySet());
            default:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof java.util.Map)) {
                    return false;
                }
                return entrySet().equals(((java.util.Map) obj).entrySet());
        }
    }

    @Override
    public final void forEach(BiConsumer biConsumer) {
        byte b = this.a;
        Map.CC.$default$forEach(this, biConsumer);
    }

    @Override
    public abstract Object get(Object obj);

    @Override
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Object obj3 = get(obj);
                if (obj3 != null) {
                    return obj3;
                }
                return obj2;
            case 1:
                Object obj4 = get(obj);
                if (obj4 != null) {
                    return obj4;
                }
                return obj2;
            case 2:
                Object obj5 = get(obj);
                if (obj5 != null) {
                    return obj5;
                }
                return obj2;
            case 3:
                Object obj6 = get(obj);
                if (obj6 != null) {
                    return obj6;
                }
                return obj2;
            case 4:
                Object obj7 = get(obj);
                if (obj7 != null) {
                    return obj7;
                }
                return obj2;
            case 5:
                Object obj8 = get(obj);
                if (obj8 != null) {
                    return obj8;
                }
                return obj2;
            default:
                Object obj9 = get(obj);
                if (obj9 != null) {
                    return obj9;
                }
                return obj2;
        }
    }

    @Override
    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        switch (this.a) {
            case 0:
                g1e g1eVar = (g1e) this.b;
                if (g1eVar == null) {
                    p1e p1eVar = (p1e) this;
                    g1e g1eVar2 = new g1e(p1eVar, p1eVar.f, p1eVar.h);
                    this.b = g1eVar2;
                    g1eVar = g1eVar2;
                }
                int i8 = 0;
                for (Object obj : g1eVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                t6e t6eVar = (t6e) this.b;
                if (t6eVar == null) {
                    d7e d7eVar = (d7e) this;
                    t6e t6eVar2 = new t6e(d7eVar, d7eVar.e);
                    this.b = t6eVar2;
                    t6eVar = t6eVar2;
                }
                int i9 = 0;
                for (Object obj2 : t6eVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                i8e i8eVar = (i8e) this.b;
                if (i8eVar == null) {
                    x8e x8eVar = (x8e) this;
                    i8e i8eVar2 = new i8e(x8eVar, x8eVar.e);
                    this.b = i8eVar2;
                    i8eVar = i8eVar2;
                }
                int i10 = 0;
                for (Object obj3 : i8eVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                sae saeVar = (sae) this.b;
                if (saeVar == null) {
                    hbe hbeVar = (hbe) this;
                    sae saeVar2 = new sae(hbeVar, hbeVar.f, hbeVar.h);
                    this.b = saeVar2;
                    saeVar = saeVar2;
                }
                int i11 = 0;
                for (Object obj4 : saeVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                kye kyeVar = (kye) this.b;
                if (kyeVar == null) {
                    oze ozeVar = (oze) this;
                    kye kyeVar2 = new kye(ozeVar, ozeVar.f, ozeVar.h);
                    this.b = kyeVar2;
                    kyeVar = kyeVar2;
                }
                int i12 = 0;
                for (Object obj5 : kyeVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                h9g h9gVar = (h9g) this.b;
                if (h9gVar == null) {
                    mag magVar = (mag) this;
                    h9g h9gVar2 = new h9g(magVar, magVar.e);
                    this.b = h9gVar2;
                    h9gVar = h9gVar2;
                }
                int i13 = 0;
                for (Object obj6 : h9gVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                ayd aydVar = (ayd) this.b;
                if (aydVar == null) {
                    zyd zydVar = (zyd) this;
                    ayd aydVar2 = new ayd(zydVar, zydVar.e);
                    this.b = aydVar2;
                    aydVar = aydVar2;
                }
                int i14 = 0;
                for (Object obj7 : aydVar) {
                    if (obj7 != null) {
                        i7 = obj7.hashCode();
                    } else {
                        i7 = 0;
                    }
                    i14 += i7;
                }
                return i14;
        }
    }

    @Override
    public final boolean isEmpty() {
        switch (this.a) {
            case 0:
                if (((p1e) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((hbe) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((oze) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                i1e i1eVar = (i1e) this.c;
                if (i1eVar == null) {
                    p1e p1eVar = (p1e) this;
                    i1e i1eVar2 = new i1e(p1eVar, new m1e(0, p1eVar.h, p1eVar.f));
                    this.c = i1eVar2;
                    return i1eVar2;
                }
                return i1eVar;
            case 1:
                x6e x6eVar = (x6e) this.c;
                if (x6eVar == null) {
                    d7e d7eVar = (d7e) this;
                    x6e x6eVar2 = new x6e(d7eVar, new a7e(0, d7eVar.e));
                    this.c = x6eVar2;
                    return x6eVar2;
                }
                return x6eVar;
            case 2:
                n8e n8eVar = (n8e) this.c;
                if (n8eVar == null) {
                    x8e x8eVar = (x8e) this;
                    n8e n8eVar2 = new n8e(x8eVar, new r8e(0, x8eVar.e));
                    this.c = n8eVar2;
                    return n8eVar2;
                }
                return n8eVar;
            case 3:
                yae yaeVar = (yae) this.c;
                if (yaeVar == null) {
                    hbe hbeVar = (hbe) this;
                    yae yaeVar2 = new yae(hbeVar, new bbe(0, hbeVar.h, hbeVar.f));
                    this.c = yaeVar2;
                    return yaeVar2;
                }
                return yaeVar;
            case 4:
                cze czeVar = (cze) this.c;
                if (czeVar == null) {
                    oze ozeVar = (oze) this;
                    cze czeVar2 = new cze(ozeVar, new ize(0, ozeVar.h, ozeVar.f));
                    this.c = czeVar2;
                    return czeVar2;
                }
                return czeVar;
            case 5:
                w9g w9gVar = (w9g) this.c;
                if (w9gVar == null) {
                    mag magVar = (mag) this;
                    w9g w9gVar2 = new w9g(magVar, new fag(0, magVar.e));
                    this.c = w9gVar2;
                    return w9gVar2;
                }
                return w9gVar;
            default:
                oyd oydVar = (oyd) this.c;
                if (oydVar == null) {
                    zyd zydVar = (zyd) this;
                    oyd oydVar2 = new oyd(zydVar, new qyd(0, zydVar.e));
                    this.c = oydVar2;
                    return oydVar2;
                }
                return oydVar;
        }
    }

    @Override
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        byte b = this.a;
        return Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override
    public final Object put(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override
    public final void putAll(java.util.Map map) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override
    public final Object putIfAbsent(Object obj, Object obj2) {
        byte b = this.a;
        return Map.CC.$default$putIfAbsent(this, obj, obj2);
    }

    @Override
    public final Object remove(Object obj) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override
    public final Object replace(Object obj, Object obj2) {
        byte b = this.a;
        return Map.CC.$default$replace(this, obj, obj2);
    }

    @Override
    public final void replaceAll(BiFunction biFunction) {
        byte b = this.a;
        Map.CC.$default$replaceAll(this, biFunction);
    }

    public final String toString() {
        boolean z = true;
        switch (this.a) {
            case 0:
                int i = ((p1e) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((g1e) entrySet()).iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (!z) {
                            sb.append(", ");
                        }
                        sb.append(entry.getKey());
                        sb.append('=');
                        sb.append(entry.getValue());
                        z = false;
                    }
                    sb.append('}');
                    return sb.toString();
                }
                wo6.j(dg9.m(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((t6e) entrySet()).iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    if (!z) {
                        sb2.append(", ");
                    }
                    sb2.append(entry2.getKey());
                    sb2.append('=');
                    sb2.append(entry2.getValue());
                    z = false;
                }
                sb2.append('}');
                return sb2.toString();
            case 2:
                StringBuilder sb3 = new StringBuilder((int) 8);
                sb3.append('{');
                Iterator it3 = ((i8e) entrySet()).iterator();
                while (it3.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it3.next();
                    if (!z) {
                        sb3.append(", ");
                    }
                    sb3.append(entry3.getKey());
                    sb3.append('=');
                    sb3.append(entry3.getValue());
                    z = false;
                }
                sb3.append('}');
                return sb3.toString();
            case 3:
                int i2 = ((hbe) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((sae) entrySet()).iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry4 = (Map.Entry) it4.next();
                        if (!z) {
                            sb4.append(", ");
                        }
                        sb4.append(entry4.getKey());
                        sb4.append('=');
                        sb4.append(entry4.getValue());
                        z = false;
                    }
                    sb4.append('}');
                    return sb4.toString();
                }
                wo6.j(dg9.m(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((oze) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((kye) entrySet()).iterator();
                    while (it5.hasNext()) {
                        Map.Entry entry5 = (Map.Entry) it5.next();
                        if (!z) {
                            sb5.append(", ");
                        }
                        sb5.append(entry5.getKey());
                        sb5.append('=');
                        sb5.append(entry5.getValue());
                        z = false;
                    }
                    sb5.append('}');
                    return sb5.toString();
                }
                wo6.j(dg9.m(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((h9g) entrySet()).iterator();
                while (it6.hasNext()) {
                    Map.Entry entry6 = (Map.Entry) it6.next();
                    if (!z) {
                        sb6.append(", ");
                    }
                    sb6.append(entry6.getKey());
                    sb6.append('=');
                    sb6.append(entry6.getValue());
                    z = false;
                }
                sb6.append('}');
                return sb6.toString();
            default:
                StringBuilder sb7 = new StringBuilder((int) 8);
                sb7.append('{');
                Iterator it7 = ((ayd) entrySet()).iterator();
                while (it7.hasNext()) {
                    Map.Entry entry7 = (Map.Entry) it7.next();
                    if (!z) {
                        sb7.append(", ");
                    }
                    sb7.append(entry7.getKey());
                    sb7.append('=');
                    sb7.append(entry7.getValue());
                    z = false;
                }
                sb7.append('}');
                return sb7.toString();
        }
    }

    @Override
    public final Collection values() {
        switch (this.a) {
            case 0:
                m1e m1eVar = (m1e) this.d;
                if (m1eVar == null) {
                    p1e p1eVar = (p1e) this;
                    m1e m1eVar2 = new m1e(1, p1eVar.h, p1eVar.f);
                    this.d = m1eVar2;
                    return m1eVar2;
                }
                return m1eVar;
            case 1:
                a7e a7eVar = (a7e) this.d;
                if (a7eVar == null) {
                    a7e a7eVar2 = new a7e(1, ((d7e) this).e);
                    this.d = a7eVar2;
                    return a7eVar2;
                }
                return a7eVar;
            case 2:
                r8e r8eVar = (r8e) this.d;
                if (r8eVar == null) {
                    r8e r8eVar2 = new r8e(1, ((x8e) this).e);
                    this.d = r8eVar2;
                    return r8eVar2;
                }
                return r8eVar;
            case 3:
                bbe bbeVar = (bbe) this.d;
                if (bbeVar == null) {
                    hbe hbeVar = (hbe) this;
                    bbe bbeVar2 = new bbe(1, hbeVar.h, hbeVar.f);
                    this.d = bbeVar2;
                    return bbeVar2;
                }
                return bbeVar;
            case 4:
                ize izeVar = (ize) this.d;
                if (izeVar == null) {
                    oze ozeVar = (oze) this;
                    ize izeVar2 = new ize(1, ozeVar.h, ozeVar.f);
                    this.d = izeVar2;
                    return izeVar2;
                }
                return izeVar;
            case 5:
                fag fagVar = (fag) this.d;
                if (fagVar == null) {
                    fag fagVar2 = new fag(1, ((mag) this).e);
                    this.d = fagVar2;
                    return fagVar2;
                }
                return fagVar;
            default:
                qyd qydVar = (qyd) this.d;
                if (qydVar == null) {
                    qyd qydVar2 = new qyd(1, ((zyd) this).e);
                    this.d = qydVar2;
                    return qydVar2;
                }
                return qydVar;
        }
    }

    @Override
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        return Map.CC.$default$replace(this, obj, obj2, obj3);
    }

    @Override
    public final boolean remove(Object obj, Object obj2) {
        byte b = this.a;
        return Map.CC.$default$remove(this, obj, obj2);
    }
}
