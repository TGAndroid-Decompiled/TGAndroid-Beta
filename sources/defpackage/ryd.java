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
public abstract class ryd implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public ryd(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ryd.b(java.util.Set):void");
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
                d0e d0eVar = (d0e) this.d;
                if (d0eVar == null) {
                    g0e g0eVar = (g0e) this;
                    d0e d0eVar2 = new d0e(1, g0eVar.h, g0eVar.f);
                    this.d = d0eVar2;
                    d0eVar = d0eVar2;
                }
                return d0eVar.contains(obj);
            case 1:
                r5e r5eVar = (r5e) this.d;
                if (r5eVar == null) {
                    r5e r5eVar2 = new r5e(1, ((u5e) this).e);
                    this.d = r5eVar2;
                    r5eVar = r5eVar2;
                }
                return r5eVar.contains(obj);
            case 2:
                i7e i7eVar = (i7e) this.d;
                if (i7eVar == null) {
                    i7e i7eVar2 = new i7e(1, ((o7e) this).e);
                    this.d = i7eVar2;
                    i7eVar = i7eVar2;
                }
                return i7eVar.contains(obj);
            case 3:
                s9e s9eVar = (s9e) this.d;
                if (s9eVar == null) {
                    z9e z9eVar = (z9e) this;
                    s9e s9eVar2 = new s9e(1, z9eVar.h, z9eVar.f);
                    this.d = s9eVar2;
                    s9eVar = s9eVar2;
                }
                return s9eVar.contains(obj);
            case 4:
                zxe zxeVar = (zxe) this.d;
                if (zxeVar == null) {
                    fye fyeVar = (fye) this;
                    zxe zxeVar2 = new zxe(1, fyeVar.h, fyeVar.f);
                    this.d = zxeVar2;
                    zxeVar = zxeVar2;
                }
                return zxeVar.contains(obj);
            case 5:
                w8g w8gVar = (w8g) this.d;
                if (w8gVar == null) {
                    w8g w8gVar2 = new w8g(1, ((d9g) this).e);
                    this.d = w8gVar2;
                    w8gVar = w8gVar2;
                }
                return w8gVar.contains(obj);
            default:
                hxd hxdVar = (hxd) this.d;
                if (hxdVar == null) {
                    hxd hxdVar2 = new hxd(1, ((qxd) this).e);
                    this.d = hxdVar2;
                    hxdVar = hxdVar2;
                }
                return hxdVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                xzd xzdVar = (xzd) this.b;
                if (xzdVar == null) {
                    g0e g0eVar = (g0e) this;
                    xzd xzdVar2 = new xzd(g0eVar, g0eVar.f, g0eVar.h);
                    this.b = xzdVar2;
                    return xzdVar2;
                }
                return xzdVar;
            case 1:
                k5e k5eVar = (k5e) this.b;
                if (k5eVar == null) {
                    u5e u5eVar = (u5e) this;
                    k5e k5eVar2 = new k5e(u5eVar, u5eVar.e);
                    this.b = k5eVar2;
                    return k5eVar2;
                }
                return k5eVar;
            case 2:
                z6e z6eVar = (z6e) this.b;
                if (z6eVar == null) {
                    o7e o7eVar = (o7e) this;
                    z6e z6eVar2 = new z6e(o7eVar, o7eVar.e);
                    this.b = z6eVar2;
                    return z6eVar2;
                }
                return z6eVar;
            case 3:
                j9e j9eVar = (j9e) this.b;
                if (j9eVar == null) {
                    z9e z9eVar = (z9e) this;
                    j9e j9eVar2 = new j9e(z9eVar, z9eVar.f, z9eVar.h);
                    this.b = j9eVar2;
                    return j9eVar2;
                }
                return j9eVar;
            case 4:
                bxe bxeVar = (bxe) this.b;
                if (bxeVar == null) {
                    fye fyeVar = (fye) this;
                    bxe bxeVar2 = new bxe(fyeVar, fyeVar.f, fyeVar.h);
                    this.b = bxeVar2;
                    return bxeVar2;
                }
                return bxeVar;
            case 5:
                y7g y7gVar = (y7g) this.b;
                if (y7gVar == null) {
                    d9g d9gVar = (d9g) this;
                    y7g y7gVar2 = new y7g(d9gVar, d9gVar.e);
                    this.b = y7gVar2;
                    return y7gVar2;
                }
                return y7gVar;
            default:
                rwd rwdVar = (rwd) this.b;
                if (rwdVar == null) {
                    qxd qxdVar = (qxd) this;
                    rwd rwdVar2 = new rwd(qxdVar, qxdVar.e);
                    this.b = rwdVar2;
                    return rwdVar2;
                }
                return rwdVar;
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
                xzd xzdVar = (xzd) this.b;
                if (xzdVar == null) {
                    g0e g0eVar = (g0e) this;
                    xzd xzdVar2 = new xzd(g0eVar, g0eVar.f, g0eVar.h);
                    this.b = xzdVar2;
                    xzdVar = xzdVar2;
                }
                int i8 = 0;
                for (Object obj : xzdVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                k5e k5eVar = (k5e) this.b;
                if (k5eVar == null) {
                    u5e u5eVar = (u5e) this;
                    k5e k5eVar2 = new k5e(u5eVar, u5eVar.e);
                    this.b = k5eVar2;
                    k5eVar = k5eVar2;
                }
                int i9 = 0;
                for (Object obj2 : k5eVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                z6e z6eVar = (z6e) this.b;
                if (z6eVar == null) {
                    o7e o7eVar = (o7e) this;
                    z6e z6eVar2 = new z6e(o7eVar, o7eVar.e);
                    this.b = z6eVar2;
                    z6eVar = z6eVar2;
                }
                int i10 = 0;
                for (Object obj3 : z6eVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                j9e j9eVar = (j9e) this.b;
                if (j9eVar == null) {
                    z9e z9eVar = (z9e) this;
                    j9e j9eVar2 = new j9e(z9eVar, z9eVar.f, z9eVar.h);
                    this.b = j9eVar2;
                    j9eVar = j9eVar2;
                }
                int i11 = 0;
                for (Object obj4 : j9eVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                bxe bxeVar = (bxe) this.b;
                if (bxeVar == null) {
                    fye fyeVar = (fye) this;
                    bxe bxeVar2 = new bxe(fyeVar, fyeVar.f, fyeVar.h);
                    this.b = bxeVar2;
                    bxeVar = bxeVar2;
                }
                int i12 = 0;
                for (Object obj5 : bxeVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                y7g y7gVar = (y7g) this.b;
                if (y7gVar == null) {
                    d9g d9gVar = (d9g) this;
                    y7g y7gVar2 = new y7g(d9gVar, d9gVar.e);
                    this.b = y7gVar2;
                    y7gVar = y7gVar2;
                }
                int i13 = 0;
                for (Object obj6 : y7gVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                rwd rwdVar = (rwd) this.b;
                if (rwdVar == null) {
                    qxd qxdVar = (qxd) this;
                    rwd rwdVar2 = new rwd(qxdVar, qxdVar.e);
                    this.b = rwdVar2;
                    rwdVar = rwdVar2;
                }
                int i14 = 0;
                for (Object obj7 : rwdVar) {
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
                if (((g0e) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((z9e) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((fye) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                zzd zzdVar = (zzd) this.c;
                if (zzdVar == null) {
                    g0e g0eVar = (g0e) this;
                    zzd zzdVar2 = new zzd(g0eVar, new d0e(0, g0eVar.h, g0eVar.f));
                    this.c = zzdVar2;
                    return zzdVar2;
                }
                return zzdVar;
            case 1:
                o5e o5eVar = (o5e) this.c;
                if (o5eVar == null) {
                    u5e u5eVar = (u5e) this;
                    o5e o5eVar2 = new o5e(u5eVar, new r5e(0, u5eVar.e));
                    this.c = o5eVar2;
                    return o5eVar2;
                }
                return o5eVar;
            case 2:
                e7e e7eVar = (e7e) this.c;
                if (e7eVar == null) {
                    o7e o7eVar = (o7e) this;
                    e7e e7eVar2 = new e7e(o7eVar, new i7e(0, o7eVar.e));
                    this.c = e7eVar2;
                    return e7eVar2;
                }
                return e7eVar;
            case 3:
                p9e p9eVar = (p9e) this.c;
                if (p9eVar == null) {
                    z9e z9eVar = (z9e) this;
                    p9e p9eVar2 = new p9e(z9eVar, new s9e(0, z9eVar.h, z9eVar.f));
                    this.c = p9eVar2;
                    return p9eVar2;
                }
                return p9eVar;
            case 4:
                txe txeVar = (txe) this.c;
                if (txeVar == null) {
                    fye fyeVar = (fye) this;
                    txe txeVar2 = new txe(fyeVar, new zxe(0, fyeVar.h, fyeVar.f));
                    this.c = txeVar2;
                    return txeVar2;
                }
                return txeVar;
            case 5:
                n8g n8gVar = (n8g) this.c;
                if (n8gVar == null) {
                    d9g d9gVar = (d9g) this;
                    n8g n8gVar2 = new n8g(d9gVar, new w8g(0, d9gVar.e));
                    this.c = n8gVar2;
                    return n8gVar2;
                }
                return n8gVar;
            default:
                fxd fxdVar = (fxd) this.c;
                if (fxdVar == null) {
                    qxd qxdVar = (qxd) this;
                    fxd fxdVar2 = new fxd(qxdVar, new hxd(0, qxdVar.e));
                    this.c = fxdVar2;
                    return fxdVar2;
                }
                return fxdVar;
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
                int i = ((g0e) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((xzd) entrySet()).iterator();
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
                to6.k(bxb.i(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((k5e) entrySet()).iterator();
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
                Iterator it3 = ((z6e) entrySet()).iterator();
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
                int i2 = ((z9e) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((j9e) entrySet()).iterator();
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
                to6.k(bxb.i(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((fye) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((bxe) entrySet()).iterator();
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
                to6.k(bxb.i(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((y7g) entrySet()).iterator();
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
                Iterator it7 = ((rwd) entrySet()).iterator();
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
                d0e d0eVar = (d0e) this.d;
                if (d0eVar == null) {
                    g0e g0eVar = (g0e) this;
                    d0e d0eVar2 = new d0e(1, g0eVar.h, g0eVar.f);
                    this.d = d0eVar2;
                    return d0eVar2;
                }
                return d0eVar;
            case 1:
                r5e r5eVar = (r5e) this.d;
                if (r5eVar == null) {
                    r5e r5eVar2 = new r5e(1, ((u5e) this).e);
                    this.d = r5eVar2;
                    return r5eVar2;
                }
                return r5eVar;
            case 2:
                i7e i7eVar = (i7e) this.d;
                if (i7eVar == null) {
                    i7e i7eVar2 = new i7e(1, ((o7e) this).e);
                    this.d = i7eVar2;
                    return i7eVar2;
                }
                return i7eVar;
            case 3:
                s9e s9eVar = (s9e) this.d;
                if (s9eVar == null) {
                    z9e z9eVar = (z9e) this;
                    s9e s9eVar2 = new s9e(1, z9eVar.h, z9eVar.f);
                    this.d = s9eVar2;
                    return s9eVar2;
                }
                return s9eVar;
            case 4:
                zxe zxeVar = (zxe) this.d;
                if (zxeVar == null) {
                    fye fyeVar = (fye) this;
                    zxe zxeVar2 = new zxe(1, fyeVar.h, fyeVar.f);
                    this.d = zxeVar2;
                    return zxeVar2;
                }
                return zxeVar;
            case 5:
                w8g w8gVar = (w8g) this.d;
                if (w8gVar == null) {
                    w8g w8gVar2 = new w8g(1, ((d9g) this).e);
                    this.d = w8gVar2;
                    return w8gVar2;
                }
                return w8gVar;
            default:
                hxd hxdVar = (hxd) this.d;
                if (hxdVar == null) {
                    hxd hxdVar2 = new hxd(1, ((qxd) this).e);
                    this.d = hxdVar2;
                    return hxdVar2;
                }
                return hxdVar;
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
