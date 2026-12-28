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
public abstract class o9g implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public o9g(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o9g.b(java.util.Set):void");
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
                abg abgVar = (abg) this.d;
                if (abgVar == null) {
                    dbg dbgVar = (dbg) this;
                    abg abgVar2 = new abg(1, dbgVar.h, dbgVar.f);
                    this.d = abgVar2;
                    abgVar = abgVar2;
                }
                return abgVar.contains(obj);
            case 1:
                ogg oggVar = (ogg) this.d;
                if (oggVar == null) {
                    ogg oggVar2 = new ogg(1, ((rgg) this).e);
                    this.d = oggVar2;
                    oggVar = oggVar2;
                }
                return oggVar.contains(obj);
            case 2:
                gig gigVar = (gig) this.d;
                if (gigVar == null) {
                    gig gigVar2 = new gig(1, ((mig) this).e);
                    this.d = gigVar2;
                    gigVar = gigVar2;
                }
                return gigVar.contains(obj);
            case 3:
                qkg qkgVar = (qkg) this.d;
                if (qkgVar == null) {
                    wkg wkgVar = (wkg) this;
                    qkg qkgVar2 = new qkg(1, wkgVar.h, wkgVar.f);
                    this.d = qkgVar2;
                    qkgVar = qkgVar2;
                }
                return qkgVar.contains(obj);
            case 4:
                w8h w8hVar = (w8h) this.d;
                if (w8hVar == null) {
                    c9h c9hVar = (c9h) this;
                    w8h w8hVar2 = new w8h(1, c9hVar.h, c9hVar.f);
                    this.d = w8hVar2;
                    w8hVar = w8hVar2;
                }
                return w8hVar.contains(obj);
            case 5:
                tji tjiVar = (tji) this.d;
                if (tjiVar == null) {
                    tji tjiVar2 = new tji(1, ((aki) this).e);
                    this.d = tjiVar2;
                    tjiVar = tjiVar2;
                }
                return tjiVar.contains(obj);
            default:
                e8g e8gVar = (e8g) this.d;
                if (e8gVar == null) {
                    e8g e8gVar2 = new e8g(1, ((n8g) this).e);
                    this.d = e8gVar2;
                    e8gVar = e8gVar2;
                }
                return e8gVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                uag uagVar = (uag) this.b;
                if (uagVar == null) {
                    dbg dbgVar = (dbg) this;
                    uag uagVar2 = new uag(dbgVar, dbgVar.f, dbgVar.h);
                    this.b = uagVar2;
                    return uagVar2;
                }
                return uagVar;
            case 1:
                hgg hggVar = (hgg) this.b;
                if (hggVar == null) {
                    rgg rggVar = (rgg) this;
                    hgg hggVar2 = new hgg(rggVar, rggVar.e);
                    this.b = hggVar2;
                    return hggVar2;
                }
                return hggVar;
            case 2:
                xhg xhgVar = (xhg) this.b;
                if (xhgVar == null) {
                    mig migVar = (mig) this;
                    xhg xhgVar2 = new xhg(migVar, migVar.e);
                    this.b = xhgVar2;
                    return xhgVar2;
                }
                return xhgVar;
            case 3:
                hkg hkgVar = (hkg) this.b;
                if (hkgVar == null) {
                    wkg wkgVar = (wkg) this;
                    hkg hkgVar2 = new hkg(wkgVar, wkgVar.f, wkgVar.h);
                    this.b = hkgVar2;
                    return hkgVar2;
                }
                return hkgVar;
            case 4:
                y7h y7hVar = (y7h) this.b;
                if (y7hVar == null) {
                    c9h c9hVar = (c9h) this;
                    y7h y7hVar2 = new y7h(c9hVar, c9hVar.f, c9hVar.h);
                    this.b = y7hVar2;
                    return y7hVar2;
                }
                return y7hVar;
            case 5:
                vii viiVar = (vii) this.b;
                if (viiVar == null) {
                    aki akiVar = (aki) this;
                    vii viiVar2 = new vii(akiVar, akiVar.e);
                    this.b = viiVar2;
                    return viiVar2;
                }
                return viiVar;
            default:
                n7g n7gVar = (n7g) this.b;
                if (n7gVar == null) {
                    n8g n8gVar = (n8g) this;
                    n7g n7gVar2 = new n7g(n8gVar, n8gVar.e);
                    this.b = n7gVar2;
                    return n7gVar2;
                }
                return n7gVar;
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
                uag uagVar = (uag) this.b;
                if (uagVar == null) {
                    dbg dbgVar = (dbg) this;
                    uag uagVar2 = new uag(dbgVar, dbgVar.f, dbgVar.h);
                    this.b = uagVar2;
                    uagVar = uagVar2;
                }
                int i8 = 0;
                for (Object obj : uagVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                hgg hggVar = (hgg) this.b;
                if (hggVar == null) {
                    rgg rggVar = (rgg) this;
                    hgg hggVar2 = new hgg(rggVar, rggVar.e);
                    this.b = hggVar2;
                    hggVar = hggVar2;
                }
                int i9 = 0;
                for (Object obj2 : hggVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                xhg xhgVar = (xhg) this.b;
                if (xhgVar == null) {
                    mig migVar = (mig) this;
                    xhg xhgVar2 = new xhg(migVar, migVar.e);
                    this.b = xhgVar2;
                    xhgVar = xhgVar2;
                }
                int i10 = 0;
                for (Object obj3 : xhgVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                hkg hkgVar = (hkg) this.b;
                if (hkgVar == null) {
                    wkg wkgVar = (wkg) this;
                    hkg hkgVar2 = new hkg(wkgVar, wkgVar.f, wkgVar.h);
                    this.b = hkgVar2;
                    hkgVar = hkgVar2;
                }
                int i11 = 0;
                for (Object obj4 : hkgVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                y7h y7hVar = (y7h) this.b;
                if (y7hVar == null) {
                    c9h c9hVar = (c9h) this;
                    y7h y7hVar2 = new y7h(c9hVar, c9hVar.f, c9hVar.h);
                    this.b = y7hVar2;
                    y7hVar = y7hVar2;
                }
                int i12 = 0;
                for (Object obj5 : y7hVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                vii viiVar = (vii) this.b;
                if (viiVar == null) {
                    aki akiVar = (aki) this;
                    vii viiVar2 = new vii(akiVar, akiVar.e);
                    this.b = viiVar2;
                    viiVar = viiVar2;
                }
                int i13 = 0;
                for (Object obj6 : viiVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                n7g n7gVar = (n7g) this.b;
                if (n7gVar == null) {
                    n8g n8gVar = (n8g) this;
                    n7g n7gVar2 = new n7g(n8gVar, n8gVar.e);
                    this.b = n7gVar2;
                    n7gVar = n7gVar2;
                }
                int i14 = 0;
                for (Object obj7 : n7gVar) {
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
                if (((dbg) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((wkg) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((c9h) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                wag wagVar = (wag) this.c;
                if (wagVar == null) {
                    dbg dbgVar = (dbg) this;
                    wag wagVar2 = new wag(dbgVar, new abg(0, dbgVar.h, dbgVar.f));
                    this.c = wagVar2;
                    return wagVar2;
                }
                return wagVar;
            case 1:
                lgg lggVar = (lgg) this.c;
                if (lggVar == null) {
                    rgg rggVar = (rgg) this;
                    lgg lggVar2 = new lgg(rggVar, new ogg(0, rggVar.e));
                    this.c = lggVar2;
                    return lggVar2;
                }
                return lggVar;
            case 2:
                cig cigVar = (cig) this.c;
                if (cigVar == null) {
                    mig migVar = (mig) this;
                    cig cigVar2 = new cig(migVar, new gig(0, migVar.e));
                    this.c = cigVar2;
                    return cigVar2;
                }
                return cigVar;
            case 3:
                nkg nkgVar = (nkg) this.c;
                if (nkgVar == null) {
                    wkg wkgVar = (wkg) this;
                    nkg nkgVar2 = new nkg(wkgVar, new qkg(0, wkgVar.h, wkgVar.f));
                    this.c = nkgVar2;
                    return nkgVar2;
                }
                return nkgVar;
            case 4:
                q8h q8hVar = (q8h) this.c;
                if (q8hVar == null) {
                    c9h c9hVar = (c9h) this;
                    q8h q8hVar2 = new q8h(c9hVar, new w8h(0, c9hVar.h, c9hVar.f));
                    this.c = q8hVar2;
                    return q8hVar2;
                }
                return q8hVar;
            case 5:
                kji kjiVar = (kji) this.c;
                if (kjiVar == null) {
                    aki akiVar = (aki) this;
                    kji kjiVar2 = new kji(akiVar, new tji(0, akiVar.e));
                    this.c = kjiVar2;
                    return kjiVar2;
                }
                return kjiVar;
            default:
                c8g c8gVar = (c8g) this.c;
                if (c8gVar == null) {
                    n8g n8gVar = (n8g) this;
                    c8g c8gVar2 = new c8g(n8gVar, new e8g(0, n8gVar.e));
                    this.c = c8gVar2;
                    return c8gVar2;
                }
                return c8gVar;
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
                int i = ((dbg) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((uag) entrySet()).iterator();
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
                ji6.l(emb.j(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((hgg) entrySet()).iterator();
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
                Iterator it3 = ((xhg) entrySet()).iterator();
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
                int i2 = ((wkg) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((hkg) entrySet()).iterator();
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
                ji6.l(emb.j(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((c9h) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((y7h) entrySet()).iterator();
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
                ji6.l(emb.j(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((vii) entrySet()).iterator();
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
                Iterator it7 = ((n7g) entrySet()).iterator();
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
                abg abgVar = (abg) this.d;
                if (abgVar == null) {
                    dbg dbgVar = (dbg) this;
                    abg abgVar2 = new abg(1, dbgVar.h, dbgVar.f);
                    this.d = abgVar2;
                    return abgVar2;
                }
                return abgVar;
            case 1:
                ogg oggVar = (ogg) this.d;
                if (oggVar == null) {
                    ogg oggVar2 = new ogg(1, ((rgg) this).e);
                    this.d = oggVar2;
                    return oggVar2;
                }
                return oggVar;
            case 2:
                gig gigVar = (gig) this.d;
                if (gigVar == null) {
                    gig gigVar2 = new gig(1, ((mig) this).e);
                    this.d = gigVar2;
                    return gigVar2;
                }
                return gigVar;
            case 3:
                qkg qkgVar = (qkg) this.d;
                if (qkgVar == null) {
                    wkg wkgVar = (wkg) this;
                    qkg qkgVar2 = new qkg(1, wkgVar.h, wkgVar.f);
                    this.d = qkgVar2;
                    return qkgVar2;
                }
                return qkgVar;
            case 4:
                w8h w8hVar = (w8h) this.d;
                if (w8hVar == null) {
                    c9h c9hVar = (c9h) this;
                    w8h w8hVar2 = new w8h(1, c9hVar.h, c9hVar.f);
                    this.d = w8hVar2;
                    return w8hVar2;
                }
                return w8hVar;
            case 5:
                tji tjiVar = (tji) this.d;
                if (tjiVar == null) {
                    tji tjiVar2 = new tji(1, ((aki) this).e);
                    this.d = tjiVar2;
                    return tjiVar2;
                }
                return tjiVar;
            default:
                e8g e8gVar = (e8g) this.d;
                if (e8gVar == null) {
                    e8g e8gVar2 = new e8g(1, ((n8g) this).e);
                    this.d = e8gVar2;
                    return e8gVar2;
                }
                return e8gVar;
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
