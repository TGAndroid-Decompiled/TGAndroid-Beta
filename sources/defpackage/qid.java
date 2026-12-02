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
public abstract class qid implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public qid(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qid.b(java.util.Set):void");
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
                dkd dkdVar = (dkd) this.d;
                if (dkdVar == null) {
                    gkd gkdVar = (gkd) this;
                    dkd dkdVar2 = new dkd(1, gkdVar.h, gkdVar.f);
                    this.d = dkdVar2;
                    dkdVar = dkdVar2;
                }
                return dkdVar.contains(obj);
            case 1:
                upd updVar = (upd) this.d;
                if (updVar == null) {
                    upd updVar2 = new upd(1, ((xpd) this).e);
                    this.d = updVar2;
                    updVar = updVar2;
                }
                return updVar.contains(obj);
            case 2:
                krd krdVar = (krd) this.d;
                if (krdVar == null) {
                    krd krdVar2 = new krd(1, ((qrd) this).e);
                    this.d = krdVar2;
                    krdVar = krdVar2;
                }
                return krdVar.contains(obj);
            case 3:
                utd utdVar = (utd) this.d;
                if (utdVar == null) {
                    aud audVar = (aud) this;
                    utd utdVar2 = new utd(1, audVar.h, audVar.f);
                    this.d = utdVar2;
                    utdVar = utdVar2;
                }
                return utdVar.contains(obj);
            case 4:
                cie cieVar = (cie) this.d;
                if (cieVar == null) {
                    iie iieVar = (iie) this;
                    cie cieVar2 = new cie(1, iieVar.h, iieVar.f);
                    this.d = cieVar2;
                    cieVar = cieVar2;
                }
                return cieVar.contains(obj);
            case 5:
                btf btfVar = (btf) this.d;
                if (btfVar == null) {
                    btf btfVar2 = new btf(1, ((itf) this).e);
                    this.d = btfVar2;
                    btfVar = btfVar2;
                }
                return btfVar.contains(obj);
            default:
                dhd dhdVar = (dhd) this.d;
                if (dhdVar == null) {
                    dhd dhdVar2 = new dhd(1, ((nhd) this).e);
                    this.d = dhdVar2;
                    dhdVar = dhdVar2;
                }
                return dhdVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                wjd wjdVar = (wjd) this.b;
                if (wjdVar == null) {
                    gkd gkdVar = (gkd) this;
                    wjd wjdVar2 = new wjd(gkdVar, gkdVar.f, gkdVar.h);
                    this.b = wjdVar2;
                    return wjdVar2;
                }
                return wjdVar;
            case 1:
                npd npdVar = (npd) this.b;
                if (npdVar == null) {
                    xpd xpdVar = (xpd) this;
                    npd npdVar2 = new npd(xpdVar, xpdVar.e);
                    this.b = npdVar2;
                    return npdVar2;
                }
                return npdVar;
            case 2:
                brd brdVar = (brd) this.b;
                if (brdVar == null) {
                    qrd qrdVar = (qrd) this;
                    brd brdVar2 = new brd(qrdVar, qrdVar.e);
                    this.b = brdVar2;
                    return brdVar2;
                }
                return brdVar;
            case 3:
                ltd ltdVar = (ltd) this.b;
                if (ltdVar == null) {
                    aud audVar = (aud) this;
                    ltd ltdVar2 = new ltd(audVar, audVar.f, audVar.h);
                    this.b = ltdVar2;
                    return ltdVar2;
                }
                return ltdVar;
            case 4:
                dhe dheVar = (dhe) this.b;
                if (dheVar == null) {
                    iie iieVar = (iie) this;
                    dhe dheVar2 = new dhe(iieVar, iieVar.f, iieVar.h);
                    this.b = dheVar2;
                    return dheVar2;
                }
                return dheVar;
            case 5:
                dsf dsfVar = (dsf) this.b;
                if (dsfVar == null) {
                    itf itfVar = (itf) this;
                    dsf dsfVar2 = new dsf(itfVar, itfVar.e);
                    this.b = dsfVar2;
                    return dsfVar2;
                }
                return dsfVar;
            default:
                ngd ngdVar = (ngd) this.b;
                if (ngdVar == null) {
                    nhd nhdVar = (nhd) this;
                    ngd ngdVar2 = new ngd(nhdVar, nhdVar.e);
                    this.b = ngdVar2;
                    return ngdVar2;
                }
                return ngdVar;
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
                wjd wjdVar = (wjd) this.b;
                if (wjdVar == null) {
                    gkd gkdVar = (gkd) this;
                    wjd wjdVar2 = new wjd(gkdVar, gkdVar.f, gkdVar.h);
                    this.b = wjdVar2;
                    wjdVar = wjdVar2;
                }
                int i8 = 0;
                for (Object obj : wjdVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                npd npdVar = (npd) this.b;
                if (npdVar == null) {
                    xpd xpdVar = (xpd) this;
                    npd npdVar2 = new npd(xpdVar, xpdVar.e);
                    this.b = npdVar2;
                    npdVar = npdVar2;
                }
                int i9 = 0;
                for (Object obj2 : npdVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                brd brdVar = (brd) this.b;
                if (brdVar == null) {
                    qrd qrdVar = (qrd) this;
                    brd brdVar2 = new brd(qrdVar, qrdVar.e);
                    this.b = brdVar2;
                    brdVar = brdVar2;
                }
                int i10 = 0;
                for (Object obj3 : brdVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                ltd ltdVar = (ltd) this.b;
                if (ltdVar == null) {
                    aud audVar = (aud) this;
                    ltd ltdVar2 = new ltd(audVar, audVar.f, audVar.h);
                    this.b = ltdVar2;
                    ltdVar = ltdVar2;
                }
                int i11 = 0;
                for (Object obj4 : ltdVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                dhe dheVar = (dhe) this.b;
                if (dheVar == null) {
                    iie iieVar = (iie) this;
                    dhe dheVar2 = new dhe(iieVar, iieVar.f, iieVar.h);
                    this.b = dheVar2;
                    dheVar = dheVar2;
                }
                int i12 = 0;
                for (Object obj5 : dheVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                dsf dsfVar = (dsf) this.b;
                if (dsfVar == null) {
                    itf itfVar = (itf) this;
                    dsf dsfVar2 = new dsf(itfVar, itfVar.e);
                    this.b = dsfVar2;
                    dsfVar = dsfVar2;
                }
                int i13 = 0;
                for (Object obj6 : dsfVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                ngd ngdVar = (ngd) this.b;
                if (ngdVar == null) {
                    nhd nhdVar = (nhd) this;
                    ngd ngdVar2 = new ngd(nhdVar, nhdVar.e);
                    this.b = ngdVar2;
                    ngdVar = ngdVar2;
                }
                int i14 = 0;
                for (Object obj7 : ngdVar) {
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
                if (((gkd) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((aud) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((iie) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                yjd yjdVar = (yjd) this.c;
                if (yjdVar == null) {
                    gkd gkdVar = (gkd) this;
                    yjd yjdVar2 = new yjd(gkdVar, new dkd(0, gkdVar.h, gkdVar.f));
                    this.c = yjdVar2;
                    return yjdVar2;
                }
                return yjdVar;
            case 1:
                rpd rpdVar = (rpd) this.c;
                if (rpdVar == null) {
                    xpd xpdVar = (xpd) this;
                    rpd rpdVar2 = new rpd(xpdVar, new upd(0, xpdVar.e));
                    this.c = rpdVar2;
                    return rpdVar2;
                }
                return rpdVar;
            case 2:
                grd grdVar = (grd) this.c;
                if (grdVar == null) {
                    qrd qrdVar = (qrd) this;
                    grd grdVar2 = new grd(qrdVar, new krd(0, qrdVar.e));
                    this.c = grdVar2;
                    return grdVar2;
                }
                return grdVar;
            case 3:
                rtd rtdVar = (rtd) this.c;
                if (rtdVar == null) {
                    aud audVar = (aud) this;
                    rtd rtdVar2 = new rtd(audVar, new utd(0, audVar.h, audVar.f));
                    this.c = rtdVar2;
                    return rtdVar2;
                }
                return rtdVar;
            case 4:
                whe wheVar = (whe) this.c;
                if (wheVar == null) {
                    iie iieVar = (iie) this;
                    whe wheVar2 = new whe(iieVar, new cie(0, iieVar.h, iieVar.f));
                    this.c = wheVar2;
                    return wheVar2;
                }
                return wheVar;
            case 5:
                ssf ssfVar = (ssf) this.c;
                if (ssfVar == null) {
                    itf itfVar = (itf) this;
                    ssf ssfVar2 = new ssf(itfVar, new btf(0, itfVar.e));
                    this.c = ssfVar2;
                    return ssfVar2;
                }
                return ssfVar;
            default:
                bhd bhdVar = (bhd) this.c;
                if (bhdVar == null) {
                    nhd nhdVar = (nhd) this;
                    bhd bhdVar2 = new bhd(nhdVar, new dhd(0, nhdVar.e));
                    this.c = bhdVar2;
                    return bhdVar2;
                }
                return bhdVar;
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
                int i = ((gkd) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((wjd) entrySet()).iterator();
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
                of6.i(dn9.k(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((npd) entrySet()).iterator();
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
                Iterator it3 = ((brd) entrySet()).iterator();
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
                int i2 = ((aud) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((ltd) entrySet()).iterator();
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
                of6.i(dn9.k(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((iie) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((dhe) entrySet()).iterator();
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
                of6.i(dn9.k(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((dsf) entrySet()).iterator();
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
                Iterator it7 = ((ngd) entrySet()).iterator();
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
                dkd dkdVar = (dkd) this.d;
                if (dkdVar == null) {
                    gkd gkdVar = (gkd) this;
                    dkd dkdVar2 = new dkd(1, gkdVar.h, gkdVar.f);
                    this.d = dkdVar2;
                    return dkdVar2;
                }
                return dkdVar;
            case 1:
                upd updVar = (upd) this.d;
                if (updVar == null) {
                    upd updVar2 = new upd(1, ((xpd) this).e);
                    this.d = updVar2;
                    return updVar2;
                }
                return updVar;
            case 2:
                krd krdVar = (krd) this.d;
                if (krdVar == null) {
                    krd krdVar2 = new krd(1, ((qrd) this).e);
                    this.d = krdVar2;
                    return krdVar2;
                }
                return krdVar;
            case 3:
                utd utdVar = (utd) this.d;
                if (utdVar == null) {
                    aud audVar = (aud) this;
                    utd utdVar2 = new utd(1, audVar.h, audVar.f);
                    this.d = utdVar2;
                    return utdVar2;
                }
                return utdVar;
            case 4:
                cie cieVar = (cie) this.d;
                if (cieVar == null) {
                    iie iieVar = (iie) this;
                    cie cieVar2 = new cie(1, iieVar.h, iieVar.f);
                    this.d = cieVar2;
                    return cieVar2;
                }
                return cieVar;
            case 5:
                btf btfVar = (btf) this.d;
                if (btfVar == null) {
                    btf btfVar2 = new btf(1, ((itf) this).e);
                    this.d = btfVar2;
                    return btfVar2;
                }
                return btfVar;
            default:
                dhd dhdVar = (dhd) this.d;
                if (dhdVar == null) {
                    dhd dhdVar2 = new dhd(1, ((nhd) this).e);
                    this.d = dhdVar2;
                    return dhdVar2;
                }
                return dhdVar;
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
