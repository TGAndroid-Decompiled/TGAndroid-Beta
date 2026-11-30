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
public abstract class ngd implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public ngd(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ngd.b(java.util.Set):void");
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
                aid aidVar = (aid) this.d;
                if (aidVar == null) {
                    did didVar = (did) this;
                    aid aidVar2 = new aid(1, didVar.h, didVar.f);
                    this.d = aidVar2;
                    aidVar = aidVar2;
                }
                return aidVar.contains(obj);
            case 1:
                pnd pndVar = (pnd) this.d;
                if (pndVar == null) {
                    pnd pndVar2 = new pnd(1, ((snd) this).e);
                    this.d = pndVar2;
                    pndVar = pndVar2;
                }
                return pndVar.contains(obj);
            case 2:
                gpd gpdVar = (gpd) this.d;
                if (gpdVar == null) {
                    gpd gpdVar2 = new gpd(1, ((mpd) this).e);
                    this.d = gpdVar2;
                    gpdVar = gpdVar2;
                }
                return gpdVar.contains(obj);
            case 3:
                qrd qrdVar = (qrd) this.d;
                if (qrdVar == null) {
                    wrd wrdVar = (wrd) this;
                    qrd qrdVar2 = new qrd(1, wrdVar.h, wrdVar.f);
                    this.d = qrdVar2;
                    qrdVar = qrdVar2;
                }
                return qrdVar.contains(obj);
            case 4:
                zfe zfeVar = (zfe) this.d;
                if (zfeVar == null) {
                    gge ggeVar = (gge) this;
                    zfe zfeVar2 = new zfe(1, ggeVar.h, ggeVar.f);
                    this.d = zfeVar2;
                    zfeVar = zfeVar2;
                }
                return zfeVar.contains(obj);
            case 5:
                yqf yqfVar = (yqf) this.d;
                if (yqfVar == null) {
                    yqf yqfVar2 = new yqf(1, ((frf) this).e);
                    this.d = yqfVar2;
                    yqfVar = yqfVar2;
                }
                return yqfVar.contains(obj);
            default:
                afd afdVar = (afd) this.d;
                if (afdVar == null) {
                    afd afdVar2 = new afd(1, ((kfd) this).e);
                    this.d = afdVar2;
                    afdVar = afdVar2;
                }
                return afdVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                thd thdVar = (thd) this.b;
                if (thdVar == null) {
                    did didVar = (did) this;
                    thd thdVar2 = new thd(didVar, didVar.f, didVar.h);
                    this.b = thdVar2;
                    return thdVar2;
                }
                return thdVar;
            case 1:
                ind indVar = (ind) this.b;
                if (indVar == null) {
                    snd sndVar = (snd) this;
                    ind indVar2 = new ind(sndVar, sndVar.e);
                    this.b = indVar2;
                    return indVar2;
                }
                return indVar;
            case 2:
                xod xodVar = (xod) this.b;
                if (xodVar == null) {
                    mpd mpdVar = (mpd) this;
                    xod xodVar2 = new xod(mpdVar, mpdVar.e);
                    this.b = xodVar2;
                    return xodVar2;
                }
                return xodVar;
            case 3:
                hrd hrdVar = (hrd) this.b;
                if (hrdVar == null) {
                    wrd wrdVar = (wrd) this;
                    hrd hrdVar2 = new hrd(wrdVar, wrdVar.f, wrdVar.h);
                    this.b = hrdVar2;
                    return hrdVar2;
                }
                return hrdVar;
            case 4:
                bfe bfeVar = (bfe) this.b;
                if (bfeVar == null) {
                    gge ggeVar = (gge) this;
                    bfe bfeVar2 = new bfe(ggeVar, ggeVar.f, ggeVar.h);
                    this.b = bfeVar2;
                    return bfeVar2;
                }
                return bfeVar;
            case 5:
                aqf aqfVar = (aqf) this.b;
                if (aqfVar == null) {
                    frf frfVar = (frf) this;
                    aqf aqfVar2 = new aqf(frfVar, frfVar.e);
                    this.b = aqfVar2;
                    return aqfVar2;
                }
                return aqfVar;
            default:
                ked kedVar = (ked) this.b;
                if (kedVar == null) {
                    kfd kfdVar = (kfd) this;
                    ked kedVar2 = new ked(kfdVar, kfdVar.e);
                    this.b = kedVar2;
                    return kedVar2;
                }
                return kedVar;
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
                thd thdVar = (thd) this.b;
                if (thdVar == null) {
                    did didVar = (did) this;
                    thd thdVar2 = new thd(didVar, didVar.f, didVar.h);
                    this.b = thdVar2;
                    thdVar = thdVar2;
                }
                int i8 = 0;
                for (Object obj : thdVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                ind indVar = (ind) this.b;
                if (indVar == null) {
                    snd sndVar = (snd) this;
                    ind indVar2 = new ind(sndVar, sndVar.e);
                    this.b = indVar2;
                    indVar = indVar2;
                }
                int i9 = 0;
                for (Object obj2 : indVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                xod xodVar = (xod) this.b;
                if (xodVar == null) {
                    mpd mpdVar = (mpd) this;
                    xod xodVar2 = new xod(mpdVar, mpdVar.e);
                    this.b = xodVar2;
                    xodVar = xodVar2;
                }
                int i10 = 0;
                for (Object obj3 : xodVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                hrd hrdVar = (hrd) this.b;
                if (hrdVar == null) {
                    wrd wrdVar = (wrd) this;
                    hrd hrdVar2 = new hrd(wrdVar, wrdVar.f, wrdVar.h);
                    this.b = hrdVar2;
                    hrdVar = hrdVar2;
                }
                int i11 = 0;
                for (Object obj4 : hrdVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                bfe bfeVar = (bfe) this.b;
                if (bfeVar == null) {
                    gge ggeVar = (gge) this;
                    bfe bfeVar2 = new bfe(ggeVar, ggeVar.f, ggeVar.h);
                    this.b = bfeVar2;
                    bfeVar = bfeVar2;
                }
                int i12 = 0;
                for (Object obj5 : bfeVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                aqf aqfVar = (aqf) this.b;
                if (aqfVar == null) {
                    frf frfVar = (frf) this;
                    aqf aqfVar2 = new aqf(frfVar, frfVar.e);
                    this.b = aqfVar2;
                    aqfVar = aqfVar2;
                }
                int i13 = 0;
                for (Object obj6 : aqfVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                ked kedVar = (ked) this.b;
                if (kedVar == null) {
                    kfd kfdVar = (kfd) this;
                    ked kedVar2 = new ked(kfdVar, kfdVar.e);
                    this.b = kedVar2;
                    kedVar = kedVar2;
                }
                int i14 = 0;
                for (Object obj7 : kedVar) {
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
                if (((did) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((wrd) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((gge) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                vhd vhdVar = (vhd) this.c;
                if (vhdVar == null) {
                    did didVar = (did) this;
                    vhd vhdVar2 = new vhd(didVar, new aid(0, didVar.h, didVar.f));
                    this.c = vhdVar2;
                    return vhdVar2;
                }
                return vhdVar;
            case 1:
                mnd mndVar = (mnd) this.c;
                if (mndVar == null) {
                    snd sndVar = (snd) this;
                    mnd mndVar2 = new mnd(sndVar, new pnd(0, sndVar.e));
                    this.c = mndVar2;
                    return mndVar2;
                }
                return mndVar;
            case 2:
                cpd cpdVar = (cpd) this.c;
                if (cpdVar == null) {
                    mpd mpdVar = (mpd) this;
                    cpd cpdVar2 = new cpd(mpdVar, new gpd(0, mpdVar.e));
                    this.c = cpdVar2;
                    return cpdVar2;
                }
                return cpdVar;
            case 3:
                nrd nrdVar = (nrd) this.c;
                if (nrdVar == null) {
                    wrd wrdVar = (wrd) this;
                    nrd nrdVar2 = new nrd(wrdVar, new qrd(0, wrdVar.h, wrdVar.f));
                    this.c = nrdVar2;
                    return nrdVar2;
                }
                return nrdVar;
            case 4:
                tfe tfeVar = (tfe) this.c;
                if (tfeVar == null) {
                    gge ggeVar = (gge) this;
                    tfe tfeVar2 = new tfe(ggeVar, new zfe(0, ggeVar.h, ggeVar.f));
                    this.c = tfeVar2;
                    return tfeVar2;
                }
                return tfeVar;
            case 5:
                pqf pqfVar = (pqf) this.c;
                if (pqfVar == null) {
                    frf frfVar = (frf) this;
                    pqf pqfVar2 = new pqf(frfVar, new yqf(0, frfVar.e));
                    this.c = pqfVar2;
                    return pqfVar2;
                }
                return pqfVar;
            default:
                yed yedVar = (yed) this.c;
                if (yedVar == null) {
                    kfd kfdVar = (kfd) this;
                    yed yedVar2 = new yed(kfdVar, new afd(0, kfdVar.e));
                    this.c = yedVar2;
                    return yedVar2;
                }
                return yedVar;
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
                int i = ((did) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((thd) entrySet()).iterator();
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
                wd6.i(jl9.j(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((ind) entrySet()).iterator();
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
                Iterator it3 = ((xod) entrySet()).iterator();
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
                int i2 = ((wrd) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((hrd) entrySet()).iterator();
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
                wd6.i(jl9.j(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((gge) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((bfe) entrySet()).iterator();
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
                wd6.i(jl9.j(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((aqf) entrySet()).iterator();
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
                Iterator it7 = ((ked) entrySet()).iterator();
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
                aid aidVar = (aid) this.d;
                if (aidVar == null) {
                    did didVar = (did) this;
                    aid aidVar2 = new aid(1, didVar.h, didVar.f);
                    this.d = aidVar2;
                    return aidVar2;
                }
                return aidVar;
            case 1:
                pnd pndVar = (pnd) this.d;
                if (pndVar == null) {
                    pnd pndVar2 = new pnd(1, ((snd) this).e);
                    this.d = pndVar2;
                    return pndVar2;
                }
                return pndVar;
            case 2:
                gpd gpdVar = (gpd) this.d;
                if (gpdVar == null) {
                    gpd gpdVar2 = new gpd(1, ((mpd) this).e);
                    this.d = gpdVar2;
                    return gpdVar2;
                }
                return gpdVar;
            case 3:
                qrd qrdVar = (qrd) this.d;
                if (qrdVar == null) {
                    wrd wrdVar = (wrd) this;
                    qrd qrdVar2 = new qrd(1, wrdVar.h, wrdVar.f);
                    this.d = qrdVar2;
                    return qrdVar2;
                }
                return qrdVar;
            case 4:
                zfe zfeVar = (zfe) this.d;
                if (zfeVar == null) {
                    gge ggeVar = (gge) this;
                    zfe zfeVar2 = new zfe(1, ggeVar.h, ggeVar.f);
                    this.d = zfeVar2;
                    return zfeVar2;
                }
                return zfeVar;
            case 5:
                yqf yqfVar = (yqf) this.d;
                if (yqfVar == null) {
                    yqf yqfVar2 = new yqf(1, ((frf) this).e);
                    this.d = yqfVar2;
                    return yqfVar2;
                }
                return yqfVar;
            default:
                afd afdVar = (afd) this.d;
                if (afdVar == null) {
                    afd afdVar2 = new afd(1, ((kfd) this).e);
                    this.d = afdVar2;
                    return afdVar2;
                }
                return afdVar;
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
