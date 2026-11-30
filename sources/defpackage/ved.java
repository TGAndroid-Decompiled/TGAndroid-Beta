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
public abstract class ved implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public ved(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ved.b(java.util.Set):void");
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
                igd igdVar = (igd) this.d;
                if (igdVar == null) {
                    lgd lgdVar = (lgd) this;
                    igd igdVar2 = new igd(1, lgdVar.h, lgdVar.f);
                    this.d = igdVar2;
                    igdVar = igdVar2;
                }
                return igdVar.contains(obj);
            case 1:
                xld xldVar = (xld) this.d;
                if (xldVar == null) {
                    xld xldVar2 = new xld(1, ((amd) this).e);
                    this.d = xldVar2;
                    xldVar = xldVar2;
                }
                return xldVar.contains(obj);
            case 2:
                ond ondVar = (ond) this.d;
                if (ondVar == null) {
                    ond ondVar2 = new ond(1, ((und) this).e);
                    this.d = ondVar2;
                    ondVar = ondVar2;
                }
                return ondVar.contains(obj);
            case 3:
                ypd ypdVar = (ypd) this.d;
                if (ypdVar == null) {
                    eqd eqdVar = (eqd) this;
                    ypd ypdVar2 = new ypd(1, eqdVar.h, eqdVar.f);
                    this.d = ypdVar2;
                    ypdVar = ypdVar2;
                }
                return ypdVar.contains(obj);
            case 4:
                hee heeVar = (hee) this.d;
                if (heeVar == null) {
                    nee neeVar = (nee) this;
                    hee heeVar2 = new hee(1, neeVar.h, neeVar.f);
                    this.d = heeVar2;
                    heeVar = heeVar2;
                }
                return heeVar.contains(obj);
            case 5:
                gpf gpfVar = (gpf) this.d;
                if (gpfVar == null) {
                    gpf gpfVar2 = new gpf(1, ((npf) this).e);
                    this.d = gpfVar2;
                    gpfVar = gpfVar2;
                }
                return gpfVar.contains(obj);
            default:
                idd iddVar = (idd) this.d;
                if (iddVar == null) {
                    idd iddVar2 = new idd(1, ((sdd) this).e);
                    this.d = iddVar2;
                    iddVar = iddVar2;
                }
                return iddVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                bgd bgdVar = (bgd) this.b;
                if (bgdVar == null) {
                    lgd lgdVar = (lgd) this;
                    bgd bgdVar2 = new bgd(lgdVar, lgdVar.f, lgdVar.h);
                    this.b = bgdVar2;
                    return bgdVar2;
                }
                return bgdVar;
            case 1:
                qld qldVar = (qld) this.b;
                if (qldVar == null) {
                    amd amdVar = (amd) this;
                    qld qldVar2 = new qld(amdVar, amdVar.e);
                    this.b = qldVar2;
                    return qldVar2;
                }
                return qldVar;
            case 2:
                fnd fndVar = (fnd) this.b;
                if (fndVar == null) {
                    und undVar = (und) this;
                    fnd fndVar2 = new fnd(undVar, undVar.e);
                    this.b = fndVar2;
                    return fndVar2;
                }
                return fndVar;
            case 3:
                ppd ppdVar = (ppd) this.b;
                if (ppdVar == null) {
                    eqd eqdVar = (eqd) this;
                    ppd ppdVar2 = new ppd(eqdVar, eqdVar.f, eqdVar.h);
                    this.b = ppdVar2;
                    return ppdVar2;
                }
                return ppdVar;
            case 4:
                hde hdeVar = (hde) this.b;
                if (hdeVar == null) {
                    nee neeVar = (nee) this;
                    hde hdeVar2 = new hde(neeVar, neeVar.f, neeVar.h);
                    this.b = hdeVar2;
                    return hdeVar2;
                }
                return hdeVar;
            case 5:
                iof iofVar = (iof) this.b;
                if (iofVar == null) {
                    npf npfVar = (npf) this;
                    iof iofVar2 = new iof(npfVar, npfVar.e);
                    this.b = iofVar2;
                    return iofVar2;
                }
                return iofVar;
            default:
                scd scdVar = (scd) this.b;
                if (scdVar == null) {
                    sdd sddVar = (sdd) this;
                    scd scdVar2 = new scd(sddVar, sddVar.e);
                    this.b = scdVar2;
                    return scdVar2;
                }
                return scdVar;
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
                bgd bgdVar = (bgd) this.b;
                if (bgdVar == null) {
                    lgd lgdVar = (lgd) this;
                    bgd bgdVar2 = new bgd(lgdVar, lgdVar.f, lgdVar.h);
                    this.b = bgdVar2;
                    bgdVar = bgdVar2;
                }
                int i8 = 0;
                for (Object obj : bgdVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                qld qldVar = (qld) this.b;
                if (qldVar == null) {
                    amd amdVar = (amd) this;
                    qld qldVar2 = new qld(amdVar, amdVar.e);
                    this.b = qldVar2;
                    qldVar = qldVar2;
                }
                int i9 = 0;
                for (Object obj2 : qldVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                fnd fndVar = (fnd) this.b;
                if (fndVar == null) {
                    und undVar = (und) this;
                    fnd fndVar2 = new fnd(undVar, undVar.e);
                    this.b = fndVar2;
                    fndVar = fndVar2;
                }
                int i10 = 0;
                for (Object obj3 : fndVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                ppd ppdVar = (ppd) this.b;
                if (ppdVar == null) {
                    eqd eqdVar = (eqd) this;
                    ppd ppdVar2 = new ppd(eqdVar, eqdVar.f, eqdVar.h);
                    this.b = ppdVar2;
                    ppdVar = ppdVar2;
                }
                int i11 = 0;
                for (Object obj4 : ppdVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                hde hdeVar = (hde) this.b;
                if (hdeVar == null) {
                    nee neeVar = (nee) this;
                    hde hdeVar2 = new hde(neeVar, neeVar.f, neeVar.h);
                    this.b = hdeVar2;
                    hdeVar = hdeVar2;
                }
                int i12 = 0;
                for (Object obj5 : hdeVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                iof iofVar = (iof) this.b;
                if (iofVar == null) {
                    npf npfVar = (npf) this;
                    iof iofVar2 = new iof(npfVar, npfVar.e);
                    this.b = iofVar2;
                    iofVar = iofVar2;
                }
                int i13 = 0;
                for (Object obj6 : iofVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                scd scdVar = (scd) this.b;
                if (scdVar == null) {
                    sdd sddVar = (sdd) this;
                    scd scdVar2 = new scd(sddVar, sddVar.e);
                    this.b = scdVar2;
                    scdVar = scdVar2;
                }
                int i14 = 0;
                for (Object obj7 : scdVar) {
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
                if (((lgd) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((eqd) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((nee) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                dgd dgdVar = (dgd) this.c;
                if (dgdVar == null) {
                    lgd lgdVar = (lgd) this;
                    dgd dgdVar2 = new dgd(lgdVar, new igd(0, lgdVar.h, lgdVar.f));
                    this.c = dgdVar2;
                    return dgdVar2;
                }
                return dgdVar;
            case 1:
                uld uldVar = (uld) this.c;
                if (uldVar == null) {
                    amd amdVar = (amd) this;
                    uld uldVar2 = new uld(amdVar, new xld(0, amdVar.e));
                    this.c = uldVar2;
                    return uldVar2;
                }
                return uldVar;
            case 2:
                knd kndVar = (knd) this.c;
                if (kndVar == null) {
                    und undVar = (und) this;
                    knd kndVar2 = new knd(undVar, new ond(0, undVar.e));
                    this.c = kndVar2;
                    return kndVar2;
                }
                return kndVar;
            case 3:
                vpd vpdVar = (vpd) this.c;
                if (vpdVar == null) {
                    eqd eqdVar = (eqd) this;
                    vpd vpdVar2 = new vpd(eqdVar, new ypd(0, eqdVar.h, eqdVar.f));
                    this.c = vpdVar2;
                    return vpdVar2;
                }
                return vpdVar;
            case 4:
                bee beeVar = (bee) this.c;
                if (beeVar == null) {
                    nee neeVar = (nee) this;
                    bee beeVar2 = new bee(neeVar, new hee(0, neeVar.h, neeVar.f));
                    this.c = beeVar2;
                    return beeVar2;
                }
                return beeVar;
            case 5:
                xof xofVar = (xof) this.c;
                if (xofVar == null) {
                    npf npfVar = (npf) this;
                    xof xofVar2 = new xof(npfVar, new gpf(0, npfVar.e));
                    this.c = xofVar2;
                    return xofVar2;
                }
                return xofVar;
            default:
                gdd gddVar = (gdd) this.c;
                if (gddVar == null) {
                    sdd sddVar = (sdd) this;
                    gdd gddVar2 = new gdd(sddVar, new idd(0, sddVar.e));
                    this.c = gddVar2;
                    return gddVar2;
                }
                return gddVar;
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
                int i = ((lgd) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((bgd) entrySet()).iterator();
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
                kr5.i(ck9.k(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((qld) entrySet()).iterator();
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
                Iterator it3 = ((fnd) entrySet()).iterator();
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
                int i2 = ((eqd) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((ppd) entrySet()).iterator();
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
                kr5.i(ck9.k(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((nee) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((hde) entrySet()).iterator();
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
                kr5.i(ck9.k(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((iof) entrySet()).iterator();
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
                Iterator it7 = ((scd) entrySet()).iterator();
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
                igd igdVar = (igd) this.d;
                if (igdVar == null) {
                    lgd lgdVar = (lgd) this;
                    igd igdVar2 = new igd(1, lgdVar.h, lgdVar.f);
                    this.d = igdVar2;
                    return igdVar2;
                }
                return igdVar;
            case 1:
                xld xldVar = (xld) this.d;
                if (xldVar == null) {
                    xld xldVar2 = new xld(1, ((amd) this).e);
                    this.d = xldVar2;
                    return xldVar2;
                }
                return xldVar;
            case 2:
                ond ondVar = (ond) this.d;
                if (ondVar == null) {
                    ond ondVar2 = new ond(1, ((und) this).e);
                    this.d = ondVar2;
                    return ondVar2;
                }
                return ondVar;
            case 3:
                ypd ypdVar = (ypd) this.d;
                if (ypdVar == null) {
                    eqd eqdVar = (eqd) this;
                    ypd ypdVar2 = new ypd(1, eqdVar.h, eqdVar.f);
                    this.d = ypdVar2;
                    return ypdVar2;
                }
                return ypdVar;
            case 4:
                hee heeVar = (hee) this.d;
                if (heeVar == null) {
                    nee neeVar = (nee) this;
                    hee heeVar2 = new hee(1, neeVar.h, neeVar.f);
                    this.d = heeVar2;
                    return heeVar2;
                }
                return heeVar;
            case 5:
                gpf gpfVar = (gpf) this.d;
                if (gpfVar == null) {
                    gpf gpfVar2 = new gpf(1, ((npf) this).e);
                    this.d = gpfVar2;
                    return gpfVar2;
                }
                return gpfVar;
            default:
                idd iddVar = (idd) this.d;
                if (iddVar == null) {
                    idd iddVar2 = new idd(1, ((sdd) this).e);
                    this.d = iddVar2;
                    return iddVar2;
                }
                return iddVar;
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
