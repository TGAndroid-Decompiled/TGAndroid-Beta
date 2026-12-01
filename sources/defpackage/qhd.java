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
public abstract class qhd implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public qhd(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qhd.b(java.util.Set):void");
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
                djd djdVar = (djd) this.d;
                if (djdVar == null) {
                    gjd gjdVar = (gjd) this;
                    djd djdVar2 = new djd(1, gjdVar.h, gjdVar.f);
                    this.d = djdVar2;
                    djdVar = djdVar2;
                }
                return djdVar.contains(obj);
            case 1:
                tod todVar = (tod) this.d;
                if (todVar == null) {
                    tod todVar2 = new tod(1, ((wod) this).e);
                    this.d = todVar2;
                    todVar = todVar2;
                }
                return todVar.contains(obj);
            case 2:
                jqd jqdVar = (jqd) this.d;
                if (jqdVar == null) {
                    jqd jqdVar2 = new jqd(1, ((pqd) this).e);
                    this.d = jqdVar2;
                    jqdVar = jqdVar2;
                }
                return jqdVar.contains(obj);
            case 3:
                usd usdVar = (usd) this.d;
                if (usdVar == null) {
                    atd atdVar = (atd) this;
                    usd usdVar2 = new usd(1, atdVar.h, atdVar.f);
                    this.d = usdVar2;
                    usdVar = usdVar2;
                }
                return usdVar.contains(obj);
            case 4:
                che cheVar = (che) this.d;
                if (cheVar == null) {
                    ihe iheVar = (ihe) this;
                    che cheVar2 = new che(1, iheVar.h, iheVar.f);
                    this.d = cheVar2;
                    cheVar = cheVar2;
                }
                return cheVar.contains(obj);
            case 5:
                asf asfVar = (asf) this.d;
                if (asfVar == null) {
                    asf asfVar2 = new asf(1, ((hsf) this).e);
                    this.d = asfVar2;
                    asfVar = asfVar2;
                }
                return asfVar.contains(obj);
            default:
                dgd dgdVar = (dgd) this.d;
                if (dgdVar == null) {
                    dgd dgdVar2 = new dgd(1, ((ngd) this).e);
                    this.d = dgdVar2;
                    dgdVar = dgdVar2;
                }
                return dgdVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                wid widVar = (wid) this.b;
                if (widVar == null) {
                    gjd gjdVar = (gjd) this;
                    wid widVar2 = new wid(gjdVar, gjdVar.f, gjdVar.h);
                    this.b = widVar2;
                    return widVar2;
                }
                return widVar;
            case 1:
                mod modVar = (mod) this.b;
                if (modVar == null) {
                    wod wodVar = (wod) this;
                    mod modVar2 = new mod(wodVar, wodVar.e);
                    this.b = modVar2;
                    return modVar2;
                }
                return modVar;
            case 2:
                aqd aqdVar = (aqd) this.b;
                if (aqdVar == null) {
                    pqd pqdVar = (pqd) this;
                    aqd aqdVar2 = new aqd(pqdVar, pqdVar.e);
                    this.b = aqdVar2;
                    return aqdVar2;
                }
                return aqdVar;
            case 3:
                ksd ksdVar = (ksd) this.b;
                if (ksdVar == null) {
                    atd atdVar = (atd) this;
                    ksd ksdVar2 = new ksd(atdVar, atdVar.f, atdVar.h);
                    this.b = ksdVar2;
                    return ksdVar2;
                }
                return ksdVar;
            case 4:
                dge dgeVar = (dge) this.b;
                if (dgeVar == null) {
                    ihe iheVar = (ihe) this;
                    dge dgeVar2 = new dge(iheVar, iheVar.f, iheVar.h);
                    this.b = dgeVar2;
                    return dgeVar2;
                }
                return dgeVar;
            case 5:
                crf crfVar = (crf) this.b;
                if (crfVar == null) {
                    hsf hsfVar = (hsf) this;
                    crf crfVar2 = new crf(hsfVar, hsfVar.e);
                    this.b = crfVar2;
                    return crfVar2;
                }
                return crfVar;
            default:
                nfd nfdVar = (nfd) this.b;
                if (nfdVar == null) {
                    ngd ngdVar = (ngd) this;
                    nfd nfdVar2 = new nfd(ngdVar, ngdVar.e);
                    this.b = nfdVar2;
                    return nfdVar2;
                }
                return nfdVar;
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
                wid widVar = (wid) this.b;
                if (widVar == null) {
                    gjd gjdVar = (gjd) this;
                    wid widVar2 = new wid(gjdVar, gjdVar.f, gjdVar.h);
                    this.b = widVar2;
                    widVar = widVar2;
                }
                int i8 = 0;
                for (Object obj : widVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                mod modVar = (mod) this.b;
                if (modVar == null) {
                    wod wodVar = (wod) this;
                    mod modVar2 = new mod(wodVar, wodVar.e);
                    this.b = modVar2;
                    modVar = modVar2;
                }
                int i9 = 0;
                for (Object obj2 : modVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                aqd aqdVar = (aqd) this.b;
                if (aqdVar == null) {
                    pqd pqdVar = (pqd) this;
                    aqd aqdVar2 = new aqd(pqdVar, pqdVar.e);
                    this.b = aqdVar2;
                    aqdVar = aqdVar2;
                }
                int i10 = 0;
                for (Object obj3 : aqdVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                ksd ksdVar = (ksd) this.b;
                if (ksdVar == null) {
                    atd atdVar = (atd) this;
                    ksd ksdVar2 = new ksd(atdVar, atdVar.f, atdVar.h);
                    this.b = ksdVar2;
                    ksdVar = ksdVar2;
                }
                int i11 = 0;
                for (Object obj4 : ksdVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                dge dgeVar = (dge) this.b;
                if (dgeVar == null) {
                    ihe iheVar = (ihe) this;
                    dge dgeVar2 = new dge(iheVar, iheVar.f, iheVar.h);
                    this.b = dgeVar2;
                    dgeVar = dgeVar2;
                }
                int i12 = 0;
                for (Object obj5 : dgeVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                crf crfVar = (crf) this.b;
                if (crfVar == null) {
                    hsf hsfVar = (hsf) this;
                    crf crfVar2 = new crf(hsfVar, hsfVar.e);
                    this.b = crfVar2;
                    crfVar = crfVar2;
                }
                int i13 = 0;
                for (Object obj6 : crfVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                nfd nfdVar = (nfd) this.b;
                if (nfdVar == null) {
                    ngd ngdVar = (ngd) this;
                    nfd nfdVar2 = new nfd(ngdVar, ngdVar.e);
                    this.b = nfdVar2;
                    nfdVar = nfdVar2;
                }
                int i14 = 0;
                for (Object obj7 : nfdVar) {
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
                if (((gjd) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((atd) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((ihe) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                yid yidVar = (yid) this.c;
                if (yidVar == null) {
                    gjd gjdVar = (gjd) this;
                    yid yidVar2 = new yid(gjdVar, new djd(0, gjdVar.h, gjdVar.f));
                    this.c = yidVar2;
                    return yidVar2;
                }
                return yidVar;
            case 1:
                qod qodVar = (qod) this.c;
                if (qodVar == null) {
                    wod wodVar = (wod) this;
                    qod qodVar2 = new qod(wodVar, new tod(0, wodVar.e));
                    this.c = qodVar2;
                    return qodVar2;
                }
                return qodVar;
            case 2:
                fqd fqdVar = (fqd) this.c;
                if (fqdVar == null) {
                    pqd pqdVar = (pqd) this;
                    fqd fqdVar2 = new fqd(pqdVar, new jqd(0, pqdVar.e));
                    this.c = fqdVar2;
                    return fqdVar2;
                }
                return fqdVar;
            case 3:
                rsd rsdVar = (rsd) this.c;
                if (rsdVar == null) {
                    atd atdVar = (atd) this;
                    rsd rsdVar2 = new rsd(atdVar, new usd(0, atdVar.h, atdVar.f));
                    this.c = rsdVar2;
                    return rsdVar2;
                }
                return rsdVar;
            case 4:
                wge wgeVar = (wge) this.c;
                if (wgeVar == null) {
                    ihe iheVar = (ihe) this;
                    wge wgeVar2 = new wge(iheVar, new che(0, iheVar.h, iheVar.f));
                    this.c = wgeVar2;
                    return wgeVar2;
                }
                return wgeVar;
            case 5:
                rrf rrfVar = (rrf) this.c;
                if (rrfVar == null) {
                    hsf hsfVar = (hsf) this;
                    rrf rrfVar2 = new rrf(hsfVar, new asf(0, hsfVar.e));
                    this.c = rrfVar2;
                    return rrfVar2;
                }
                return rrfVar;
            default:
                bgd bgdVar = (bgd) this.c;
                if (bgdVar == null) {
                    ngd ngdVar = (ngd) this;
                    bgd bgdVar2 = new bgd(ngdVar, new dgd(0, ngdVar.e));
                    this.c = bgdVar2;
                    return bgdVar2;
                }
                return bgdVar;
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
                int i = ((gjd) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((wid) entrySet()).iterator();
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
                ue6.j(mm9.j(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((mod) entrySet()).iterator();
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
                Iterator it3 = ((aqd) entrySet()).iterator();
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
                int i2 = ((atd) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((ksd) entrySet()).iterator();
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
                ue6.j(mm9.j(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((ihe) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((dge) entrySet()).iterator();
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
                ue6.j(mm9.j(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((crf) entrySet()).iterator();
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
                Iterator it7 = ((nfd) entrySet()).iterator();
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
                djd djdVar = (djd) this.d;
                if (djdVar == null) {
                    gjd gjdVar = (gjd) this;
                    djd djdVar2 = new djd(1, gjdVar.h, gjdVar.f);
                    this.d = djdVar2;
                    return djdVar2;
                }
                return djdVar;
            case 1:
                tod todVar = (tod) this.d;
                if (todVar == null) {
                    tod todVar2 = new tod(1, ((wod) this).e);
                    this.d = todVar2;
                    return todVar2;
                }
                return todVar;
            case 2:
                jqd jqdVar = (jqd) this.d;
                if (jqdVar == null) {
                    jqd jqdVar2 = new jqd(1, ((pqd) this).e);
                    this.d = jqdVar2;
                    return jqdVar2;
                }
                return jqdVar;
            case 3:
                usd usdVar = (usd) this.d;
                if (usdVar == null) {
                    atd atdVar = (atd) this;
                    usd usdVar2 = new usd(1, atdVar.h, atdVar.f);
                    this.d = usdVar2;
                    return usdVar2;
                }
                return usdVar;
            case 4:
                che cheVar = (che) this.d;
                if (cheVar == null) {
                    ihe iheVar = (ihe) this;
                    che cheVar2 = new che(1, iheVar.h, iheVar.f);
                    this.d = cheVar2;
                    return cheVar2;
                }
                return cheVar;
            case 5:
                asf asfVar = (asf) this.d;
                if (asfVar == null) {
                    asf asfVar2 = new asf(1, ((hsf) this).e);
                    this.d = asfVar2;
                    return asfVar2;
                }
                return asfVar;
            default:
                dgd dgdVar = (dgd) this.d;
                if (dgdVar == null) {
                    dgd dgdVar2 = new dgd(1, ((ngd) this).e);
                    this.d = dgdVar2;
                    return dgdVar2;
                }
                return dgdVar;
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
