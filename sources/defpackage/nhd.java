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
public abstract class nhd implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public nhd(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhd.b(java.util.Set):void");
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
                ajd ajdVar = (ajd) this.d;
                if (ajdVar == null) {
                    djd djdVar = (djd) this;
                    ajd ajdVar2 = new ajd(1, djdVar.h, djdVar.f);
                    this.d = ajdVar2;
                    ajdVar = ajdVar2;
                }
                return ajdVar.contains(obj);
            case 1:
                qod qodVar = (qod) this.d;
                if (qodVar == null) {
                    qod qodVar2 = new qod(1, ((tod) this).e);
                    this.d = qodVar2;
                    qodVar = qodVar2;
                }
                return qodVar.contains(obj);
            case 2:
                gqd gqdVar = (gqd) this.d;
                if (gqdVar == null) {
                    gqd gqdVar2 = new gqd(1, ((mqd) this).e);
                    this.d = gqdVar2;
                    gqdVar = gqdVar2;
                }
                return gqdVar.contains(obj);
            case 3:
                rsd rsdVar = (rsd) this.d;
                if (rsdVar == null) {
                    xsd xsdVar = (xsd) this;
                    rsd rsdVar2 = new rsd(1, xsdVar.h, xsdVar.f);
                    this.d = rsdVar2;
                    rsdVar = rsdVar2;
                }
                return rsdVar.contains(obj);
            case 4:
                zge zgeVar = (zge) this.d;
                if (zgeVar == null) {
                    fhe fheVar = (fhe) this;
                    zge zgeVar2 = new zge(1, fheVar.h, fheVar.f);
                    this.d = zgeVar2;
                    zgeVar = zgeVar2;
                }
                return zgeVar.contains(obj);
            case 5:
                xrf xrfVar = (xrf) this.d;
                if (xrfVar == null) {
                    xrf xrfVar2 = new xrf(1, ((esf) this).e);
                    this.d = xrfVar2;
                    xrfVar = xrfVar2;
                }
                return xrfVar.contains(obj);
            default:
                agd agdVar = (agd) this.d;
                if (agdVar == null) {
                    agd agdVar2 = new agd(1, ((kgd) this).e);
                    this.d = agdVar2;
                    agdVar = agdVar2;
                }
                return agdVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                tid tidVar = (tid) this.b;
                if (tidVar == null) {
                    djd djdVar = (djd) this;
                    tid tidVar2 = new tid(djdVar, djdVar.f, djdVar.h);
                    this.b = tidVar2;
                    return tidVar2;
                }
                return tidVar;
            case 1:
                jod jodVar = (jod) this.b;
                if (jodVar == null) {
                    tod todVar = (tod) this;
                    jod jodVar2 = new jod(todVar, todVar.e);
                    this.b = jodVar2;
                    return jodVar2;
                }
                return jodVar;
            case 2:
                xpd xpdVar = (xpd) this.b;
                if (xpdVar == null) {
                    mqd mqdVar = (mqd) this;
                    xpd xpdVar2 = new xpd(mqdVar, mqdVar.e);
                    this.b = xpdVar2;
                    return xpdVar2;
                }
                return xpdVar;
            case 3:
                hsd hsdVar = (hsd) this.b;
                if (hsdVar == null) {
                    xsd xsdVar = (xsd) this;
                    hsd hsdVar2 = new hsd(xsdVar, xsdVar.f, xsdVar.h);
                    this.b = hsdVar2;
                    return hsdVar2;
                }
                return hsdVar;
            case 4:
                age ageVar = (age) this.b;
                if (ageVar == null) {
                    fhe fheVar = (fhe) this;
                    age ageVar2 = new age(fheVar, fheVar.f, fheVar.h);
                    this.b = ageVar2;
                    return ageVar2;
                }
                return ageVar;
            case 5:
                zqf zqfVar = (zqf) this.b;
                if (zqfVar == null) {
                    esf esfVar = (esf) this;
                    zqf zqfVar2 = new zqf(esfVar, esfVar.e);
                    this.b = zqfVar2;
                    return zqfVar2;
                }
                return zqfVar;
            default:
                kfd kfdVar = (kfd) this.b;
                if (kfdVar == null) {
                    kgd kgdVar = (kgd) this;
                    kfd kfdVar2 = new kfd(kgdVar, kgdVar.e);
                    this.b = kfdVar2;
                    return kfdVar2;
                }
                return kfdVar;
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
                tid tidVar = (tid) this.b;
                if (tidVar == null) {
                    djd djdVar = (djd) this;
                    tid tidVar2 = new tid(djdVar, djdVar.f, djdVar.h);
                    this.b = tidVar2;
                    tidVar = tidVar2;
                }
                int i8 = 0;
                for (Object obj : tidVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                jod jodVar = (jod) this.b;
                if (jodVar == null) {
                    tod todVar = (tod) this;
                    jod jodVar2 = new jod(todVar, todVar.e);
                    this.b = jodVar2;
                    jodVar = jodVar2;
                }
                int i9 = 0;
                for (Object obj2 : jodVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                xpd xpdVar = (xpd) this.b;
                if (xpdVar == null) {
                    mqd mqdVar = (mqd) this;
                    xpd xpdVar2 = new xpd(mqdVar, mqdVar.e);
                    this.b = xpdVar2;
                    xpdVar = xpdVar2;
                }
                int i10 = 0;
                for (Object obj3 : xpdVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                hsd hsdVar = (hsd) this.b;
                if (hsdVar == null) {
                    xsd xsdVar = (xsd) this;
                    hsd hsdVar2 = new hsd(xsdVar, xsdVar.f, xsdVar.h);
                    this.b = hsdVar2;
                    hsdVar = hsdVar2;
                }
                int i11 = 0;
                for (Object obj4 : hsdVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                age ageVar = (age) this.b;
                if (ageVar == null) {
                    fhe fheVar = (fhe) this;
                    age ageVar2 = new age(fheVar, fheVar.f, fheVar.h);
                    this.b = ageVar2;
                    ageVar = ageVar2;
                }
                int i12 = 0;
                for (Object obj5 : ageVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                zqf zqfVar = (zqf) this.b;
                if (zqfVar == null) {
                    esf esfVar = (esf) this;
                    zqf zqfVar2 = new zqf(esfVar, esfVar.e);
                    this.b = zqfVar2;
                    zqfVar = zqfVar2;
                }
                int i13 = 0;
                for (Object obj6 : zqfVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                kfd kfdVar = (kfd) this.b;
                if (kfdVar == null) {
                    kgd kgdVar = (kgd) this;
                    kfd kfdVar2 = new kfd(kgdVar, kgdVar.e);
                    this.b = kfdVar2;
                    kfdVar = kfdVar2;
                }
                int i14 = 0;
                for (Object obj7 : kfdVar) {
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
                if (((djd) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((xsd) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((fhe) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                vid vidVar = (vid) this.c;
                if (vidVar == null) {
                    djd djdVar = (djd) this;
                    vid vidVar2 = new vid(djdVar, new ajd(0, djdVar.h, djdVar.f));
                    this.c = vidVar2;
                    return vidVar2;
                }
                return vidVar;
            case 1:
                nod nodVar = (nod) this.c;
                if (nodVar == null) {
                    tod todVar = (tod) this;
                    nod nodVar2 = new nod(todVar, new qod(0, todVar.e));
                    this.c = nodVar2;
                    return nodVar2;
                }
                return nodVar;
            case 2:
                cqd cqdVar = (cqd) this.c;
                if (cqdVar == null) {
                    mqd mqdVar = (mqd) this;
                    cqd cqdVar2 = new cqd(mqdVar, new gqd(0, mqdVar.e));
                    this.c = cqdVar2;
                    return cqdVar2;
                }
                return cqdVar;
            case 3:
                osd osdVar = (osd) this.c;
                if (osdVar == null) {
                    xsd xsdVar = (xsd) this;
                    osd osdVar2 = new osd(xsdVar, new rsd(0, xsdVar.h, xsdVar.f));
                    this.c = osdVar2;
                    return osdVar2;
                }
                return osdVar;
            case 4:
                tge tgeVar = (tge) this.c;
                if (tgeVar == null) {
                    fhe fheVar = (fhe) this;
                    tge tgeVar2 = new tge(fheVar, new zge(0, fheVar.h, fheVar.f));
                    this.c = tgeVar2;
                    return tgeVar2;
                }
                return tgeVar;
            case 5:
                orf orfVar = (orf) this.c;
                if (orfVar == null) {
                    esf esfVar = (esf) this;
                    orf orfVar2 = new orf(esfVar, new xrf(0, esfVar.e));
                    this.c = orfVar2;
                    return orfVar2;
                }
                return orfVar;
            default:
                yfd yfdVar = (yfd) this.c;
                if (yfdVar == null) {
                    kgd kgdVar = (kgd) this;
                    yfd yfdVar2 = new yfd(kgdVar, new agd(0, kgdVar.e));
                    this.c = yfdVar2;
                    return yfdVar2;
                }
                return yfdVar;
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
                int i = ((djd) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((tid) entrySet()).iterator();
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
                te6.j(jm9.j(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((jod) entrySet()).iterator();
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
                Iterator it3 = ((xpd) entrySet()).iterator();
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
                int i2 = ((xsd) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((hsd) entrySet()).iterator();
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
                te6.j(jm9.j(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((fhe) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((age) entrySet()).iterator();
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
                te6.j(jm9.j(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((zqf) entrySet()).iterator();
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
                Iterator it7 = ((kfd) entrySet()).iterator();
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
                ajd ajdVar = (ajd) this.d;
                if (ajdVar == null) {
                    djd djdVar = (djd) this;
                    ajd ajdVar2 = new ajd(1, djdVar.h, djdVar.f);
                    this.d = ajdVar2;
                    return ajdVar2;
                }
                return ajdVar;
            case 1:
                qod qodVar = (qod) this.d;
                if (qodVar == null) {
                    qod qodVar2 = new qod(1, ((tod) this).e);
                    this.d = qodVar2;
                    return qodVar2;
                }
                return qodVar;
            case 2:
                gqd gqdVar = (gqd) this.d;
                if (gqdVar == null) {
                    gqd gqdVar2 = new gqd(1, ((mqd) this).e);
                    this.d = gqdVar2;
                    return gqdVar2;
                }
                return gqdVar;
            case 3:
                rsd rsdVar = (rsd) this.d;
                if (rsdVar == null) {
                    xsd xsdVar = (xsd) this;
                    rsd rsdVar2 = new rsd(1, xsdVar.h, xsdVar.f);
                    this.d = rsdVar2;
                    return rsdVar2;
                }
                return rsdVar;
            case 4:
                zge zgeVar = (zge) this.d;
                if (zgeVar == null) {
                    fhe fheVar = (fhe) this;
                    zge zgeVar2 = new zge(1, fheVar.h, fheVar.f);
                    this.d = zgeVar2;
                    return zgeVar2;
                }
                return zgeVar;
            case 5:
                xrf xrfVar = (xrf) this.d;
                if (xrfVar == null) {
                    xrf xrfVar2 = new xrf(1, ((esf) this).e);
                    this.d = xrfVar2;
                    return xrfVar2;
                }
                return xrfVar;
            default:
                agd agdVar = (agd) this.d;
                if (agdVar == null) {
                    agd agdVar2 = new agd(1, ((kgd) this).e);
                    this.d = agdVar2;
                    return agdVar2;
                }
                return agdVar;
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
