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
public abstract class kqd implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public kqd(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kqd.b(java.util.Set):void");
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
                xrd xrdVar = (xrd) this.d;
                if (xrdVar == null) {
                    asd asdVar = (asd) this;
                    xrd xrdVar2 = new xrd(1, asdVar.h, asdVar.f);
                    this.d = xrdVar2;
                    xrdVar = xrdVar2;
                }
                return xrdVar.contains(obj);
            case 1:
                oxd oxdVar = (oxd) this.d;
                if (oxdVar == null) {
                    oxd oxdVar2 = new oxd(1, ((rxd) this).e);
                    this.d = oxdVar2;
                    oxdVar = oxdVar2;
                }
                return oxdVar.contains(obj);
            case 2:
                fzd fzdVar = (fzd) this.d;
                if (fzdVar == null) {
                    fzd fzdVar2 = new fzd(1, ((lzd) this).e);
                    this.d = fzdVar2;
                    fzdVar = fzdVar2;
                }
                return fzdVar.contains(obj);
            case 3:
                q1e q1eVar = (q1e) this.d;
                if (q1eVar == null) {
                    w1e w1eVar = (w1e) this;
                    q1e q1eVar2 = new q1e(1, w1eVar.h, w1eVar.f);
                    this.d = q1eVar2;
                    q1eVar = q1eVar2;
                }
                return q1eVar.contains(obj);
            case 4:
                wpe wpeVar = (wpe) this.d;
                if (wpeVar == null) {
                    cqe cqeVar = (cqe) this;
                    wpe wpeVar2 = new wpe(1, cqeVar.h, cqeVar.f);
                    this.d = wpeVar2;
                    wpeVar = wpeVar2;
                }
                return wpeVar.contains(obj);
            case 5:
                v0g v0gVar = (v0g) this.d;
                if (v0gVar == null) {
                    v0g v0gVar2 = new v0g(1, ((c1g) this).e);
                    this.d = v0gVar2;
                    v0gVar = v0gVar2;
                }
                return v0gVar.contains(obj);
            default:
                xod xodVar = (xod) this.d;
                if (xodVar == null) {
                    xod xodVar2 = new xod(1, ((hpd) this).e);
                    this.d = xodVar2;
                    xodVar = xodVar2;
                }
                return xodVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                qrd qrdVar = (qrd) this.b;
                if (qrdVar == null) {
                    asd asdVar = (asd) this;
                    qrd qrdVar2 = new qrd(asdVar, asdVar.f, asdVar.h);
                    this.b = qrdVar2;
                    return qrdVar2;
                }
                return qrdVar;
            case 1:
                hxd hxdVar = (hxd) this.b;
                if (hxdVar == null) {
                    rxd rxdVar = (rxd) this;
                    hxd hxdVar2 = new hxd(rxdVar, rxdVar.e);
                    this.b = hxdVar2;
                    return hxdVar2;
                }
                return hxdVar;
            case 2:
                wyd wydVar = (wyd) this.b;
                if (wydVar == null) {
                    lzd lzdVar = (lzd) this;
                    wyd wydVar2 = new wyd(lzdVar, lzdVar.e);
                    this.b = wydVar2;
                    return wydVar2;
                }
                return wydVar;
            case 3:
                h1e h1eVar = (h1e) this.b;
                if (h1eVar == null) {
                    w1e w1eVar = (w1e) this;
                    h1e h1eVar2 = new h1e(w1eVar, w1eVar.f, w1eVar.h);
                    this.b = h1eVar2;
                    return h1eVar2;
                }
                return h1eVar;
            case 4:
                yoe yoeVar = (yoe) this.b;
                if (yoeVar == null) {
                    cqe cqeVar = (cqe) this;
                    yoe yoeVar2 = new yoe(cqeVar, cqeVar.f, cqeVar.h);
                    this.b = yoeVar2;
                    return yoeVar2;
                }
                return yoeVar;
            case 5:
                xzf xzfVar = (xzf) this.b;
                if (xzfVar == null) {
                    c1g c1gVar = (c1g) this;
                    xzf xzfVar2 = new xzf(c1gVar, c1gVar.e);
                    this.b = xzfVar2;
                    return xzfVar2;
                }
                return xzfVar;
            default:
                hod hodVar = (hod) this.b;
                if (hodVar == null) {
                    hpd hpdVar = (hpd) this;
                    hod hodVar2 = new hod(hpdVar, hpdVar.e);
                    this.b = hodVar2;
                    return hodVar2;
                }
                return hodVar;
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
                qrd qrdVar = (qrd) this.b;
                if (qrdVar == null) {
                    asd asdVar = (asd) this;
                    qrd qrdVar2 = new qrd(asdVar, asdVar.f, asdVar.h);
                    this.b = qrdVar2;
                    qrdVar = qrdVar2;
                }
                int i8 = 0;
                for (Object obj : qrdVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                hxd hxdVar = (hxd) this.b;
                if (hxdVar == null) {
                    rxd rxdVar = (rxd) this;
                    hxd hxdVar2 = new hxd(rxdVar, rxdVar.e);
                    this.b = hxdVar2;
                    hxdVar = hxdVar2;
                }
                int i9 = 0;
                for (Object obj2 : hxdVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                wyd wydVar = (wyd) this.b;
                if (wydVar == null) {
                    lzd lzdVar = (lzd) this;
                    wyd wydVar2 = new wyd(lzdVar, lzdVar.e);
                    this.b = wydVar2;
                    wydVar = wydVar2;
                }
                int i10 = 0;
                for (Object obj3 : wydVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                h1e h1eVar = (h1e) this.b;
                if (h1eVar == null) {
                    w1e w1eVar = (w1e) this;
                    h1e h1eVar2 = new h1e(w1eVar, w1eVar.f, w1eVar.h);
                    this.b = h1eVar2;
                    h1eVar = h1eVar2;
                }
                int i11 = 0;
                for (Object obj4 : h1eVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                yoe yoeVar = (yoe) this.b;
                if (yoeVar == null) {
                    cqe cqeVar = (cqe) this;
                    yoe yoeVar2 = new yoe(cqeVar, cqeVar.f, cqeVar.h);
                    this.b = yoeVar2;
                    yoeVar = yoeVar2;
                }
                int i12 = 0;
                for (Object obj5 : yoeVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                xzf xzfVar = (xzf) this.b;
                if (xzfVar == null) {
                    c1g c1gVar = (c1g) this;
                    xzf xzfVar2 = new xzf(c1gVar, c1gVar.e);
                    this.b = xzfVar2;
                    xzfVar = xzfVar2;
                }
                int i13 = 0;
                for (Object obj6 : xzfVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                hod hodVar = (hod) this.b;
                if (hodVar == null) {
                    hpd hpdVar = (hpd) this;
                    hod hodVar2 = new hod(hpdVar, hpdVar.e);
                    this.b = hodVar2;
                    hodVar = hodVar2;
                }
                int i14 = 0;
                for (Object obj7 : hodVar) {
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
                if (((asd) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((w1e) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((cqe) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                srd srdVar = (srd) this.c;
                if (srdVar == null) {
                    asd asdVar = (asd) this;
                    srd srdVar2 = new srd(asdVar, new xrd(0, asdVar.h, asdVar.f));
                    this.c = srdVar2;
                    return srdVar2;
                }
                return srdVar;
            case 1:
                lxd lxdVar = (lxd) this.c;
                if (lxdVar == null) {
                    rxd rxdVar = (rxd) this;
                    lxd lxdVar2 = new lxd(rxdVar, new oxd(0, rxdVar.e));
                    this.c = lxdVar2;
                    return lxdVar2;
                }
                return lxdVar;
            case 2:
                bzd bzdVar = (bzd) this.c;
                if (bzdVar == null) {
                    lzd lzdVar = (lzd) this;
                    bzd bzdVar2 = new bzd(lzdVar, new fzd(0, lzdVar.e));
                    this.c = bzdVar2;
                    return bzdVar2;
                }
                return bzdVar;
            case 3:
                n1e n1eVar = (n1e) this.c;
                if (n1eVar == null) {
                    w1e w1eVar = (w1e) this;
                    n1e n1eVar2 = new n1e(w1eVar, new q1e(0, w1eVar.h, w1eVar.f));
                    this.c = n1eVar2;
                    return n1eVar2;
                }
                return n1eVar;
            case 4:
                qpe qpeVar = (qpe) this.c;
                if (qpeVar == null) {
                    cqe cqeVar = (cqe) this;
                    qpe qpeVar2 = new qpe(cqeVar, new wpe(0, cqeVar.h, cqeVar.f));
                    this.c = qpeVar2;
                    return qpeVar2;
                }
                return qpeVar;
            case 5:
                m0g m0gVar = (m0g) this.c;
                if (m0gVar == null) {
                    c1g c1gVar = (c1g) this;
                    m0g m0gVar2 = new m0g(c1gVar, new v0g(0, c1gVar.e));
                    this.c = m0gVar2;
                    return m0gVar2;
                }
                return m0gVar;
            default:
                vod vodVar = (vod) this.c;
                if (vodVar == null) {
                    hpd hpdVar = (hpd) this;
                    vod vodVar2 = new vod(hpdVar, new xod(0, hpdVar.e));
                    this.c = vodVar2;
                    return vodVar2;
                }
                return vodVar;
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
                int i = ((asd) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((qrd) entrySet()).iterator();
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
                vi6.i(nu9.k(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((hxd) entrySet()).iterator();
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
                Iterator it3 = ((wyd) entrySet()).iterator();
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
                int i2 = ((w1e) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((h1e) entrySet()).iterator();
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
                vi6.i(nu9.k(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((cqe) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((yoe) entrySet()).iterator();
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
                vi6.i(nu9.k(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((xzf) entrySet()).iterator();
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
                Iterator it7 = ((hod) entrySet()).iterator();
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
                xrd xrdVar = (xrd) this.d;
                if (xrdVar == null) {
                    asd asdVar = (asd) this;
                    xrd xrdVar2 = new xrd(1, asdVar.h, asdVar.f);
                    this.d = xrdVar2;
                    return xrdVar2;
                }
                return xrdVar;
            case 1:
                oxd oxdVar = (oxd) this.d;
                if (oxdVar == null) {
                    oxd oxdVar2 = new oxd(1, ((rxd) this).e);
                    this.d = oxdVar2;
                    return oxdVar2;
                }
                return oxdVar;
            case 2:
                fzd fzdVar = (fzd) this.d;
                if (fzdVar == null) {
                    fzd fzdVar2 = new fzd(1, ((lzd) this).e);
                    this.d = fzdVar2;
                    return fzdVar2;
                }
                return fzdVar;
            case 3:
                q1e q1eVar = (q1e) this.d;
                if (q1eVar == null) {
                    w1e w1eVar = (w1e) this;
                    q1e q1eVar2 = new q1e(1, w1eVar.h, w1eVar.f);
                    this.d = q1eVar2;
                    return q1eVar2;
                }
                return q1eVar;
            case 4:
                wpe wpeVar = (wpe) this.d;
                if (wpeVar == null) {
                    cqe cqeVar = (cqe) this;
                    wpe wpeVar2 = new wpe(1, cqeVar.h, cqeVar.f);
                    this.d = wpeVar2;
                    return wpeVar2;
                }
                return wpeVar;
            case 5:
                v0g v0gVar = (v0g) this.d;
                if (v0gVar == null) {
                    v0g v0gVar2 = new v0g(1, ((c1g) this).e);
                    this.d = v0gVar2;
                    return v0gVar2;
                }
                return v0gVar;
            default:
                xod xodVar = (xod) this.d;
                if (xodVar == null) {
                    xod xodVar2 = new xod(1, ((hpd) this).e);
                    this.d = xodVar2;
                    return xodVar2;
                }
                return xodVar;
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
