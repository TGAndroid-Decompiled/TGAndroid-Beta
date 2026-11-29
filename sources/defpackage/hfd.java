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
public abstract class hfd implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public hfd(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hfd.b(java.util.Set):void");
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
                ugd ugdVar = (ugd) this.d;
                if (ugdVar == null) {
                    xgd xgdVar = (xgd) this;
                    ugd ugdVar2 = new ugd(1, xgdVar.h, xgdVar.f);
                    this.d = ugdVar2;
                    ugdVar = ugdVar2;
                }
                return ugdVar.contains(obj);
            case 1:
                jmd jmdVar = (jmd) this.d;
                if (jmdVar == null) {
                    jmd jmdVar2 = new jmd(1, ((mmd) this).e);
                    this.d = jmdVar2;
                    jmdVar = jmdVar2;
                }
                return jmdVar.contains(obj);
            case 2:
                aod aodVar = (aod) this.d;
                if (aodVar == null) {
                    aod aodVar2 = new aod(1, ((god) this).e);
                    this.d = aodVar2;
                    aodVar = aodVar2;
                }
                return aodVar.contains(obj);
            case 3:
                kqd kqdVar = (kqd) this.d;
                if (kqdVar == null) {
                    qqd qqdVar = (qqd) this;
                    kqd kqdVar2 = new kqd(1, qqdVar.h, qqdVar.f);
                    this.d = kqdVar2;
                    kqdVar = kqdVar2;
                }
                return kqdVar.contains(obj);
            case 4:
                tee teeVar = (tee) this.d;
                if (teeVar == null) {
                    afe afeVar = (afe) this;
                    tee teeVar2 = new tee(1, afeVar.h, afeVar.f);
                    this.d = teeVar2;
                    teeVar = teeVar2;
                }
                return teeVar.contains(obj);
            case 5:
                spf spfVar = (spf) this.d;
                if (spfVar == null) {
                    spf spfVar2 = new spf(1, ((zpf) this).e);
                    this.d = spfVar2;
                    spfVar = spfVar2;
                }
                return spfVar.contains(obj);
            default:
                udd uddVar = (udd) this.d;
                if (uddVar == null) {
                    udd uddVar2 = new udd(1, ((eed) this).e);
                    this.d = uddVar2;
                    uddVar = uddVar2;
                }
                return uddVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                ngd ngdVar = (ngd) this.b;
                if (ngdVar == null) {
                    xgd xgdVar = (xgd) this;
                    ngd ngdVar2 = new ngd(xgdVar, xgdVar.f, xgdVar.h);
                    this.b = ngdVar2;
                    return ngdVar2;
                }
                return ngdVar;
            case 1:
                cmd cmdVar = (cmd) this.b;
                if (cmdVar == null) {
                    mmd mmdVar = (mmd) this;
                    cmd cmdVar2 = new cmd(mmdVar, mmdVar.e);
                    this.b = cmdVar2;
                    return cmdVar2;
                }
                return cmdVar;
            case 2:
                rnd rndVar = (rnd) this.b;
                if (rndVar == null) {
                    god godVar = (god) this;
                    rnd rndVar2 = new rnd(godVar, godVar.e);
                    this.b = rndVar2;
                    return rndVar2;
                }
                return rndVar;
            case 3:
                bqd bqdVar = (bqd) this.b;
                if (bqdVar == null) {
                    qqd qqdVar = (qqd) this;
                    bqd bqdVar2 = new bqd(qqdVar, qqdVar.f, qqdVar.h);
                    this.b = bqdVar2;
                    return bqdVar2;
                }
                return bqdVar;
            case 4:
                vde vdeVar = (vde) this.b;
                if (vdeVar == null) {
                    afe afeVar = (afe) this;
                    vde vdeVar2 = new vde(afeVar, afeVar.f, afeVar.h);
                    this.b = vdeVar2;
                    return vdeVar2;
                }
                return vdeVar;
            case 5:
                uof uofVar = (uof) this.b;
                if (uofVar == null) {
                    zpf zpfVar = (zpf) this;
                    uof uofVar2 = new uof(zpfVar, zpfVar.e);
                    this.b = uofVar2;
                    return uofVar2;
                }
                return uofVar;
            default:
                edd eddVar = (edd) this.b;
                if (eddVar == null) {
                    eed eedVar = (eed) this;
                    edd eddVar2 = new edd(eedVar, eedVar.e);
                    this.b = eddVar2;
                    return eddVar2;
                }
                return eddVar;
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
                ngd ngdVar = (ngd) this.b;
                if (ngdVar == null) {
                    xgd xgdVar = (xgd) this;
                    ngd ngdVar2 = new ngd(xgdVar, xgdVar.f, xgdVar.h);
                    this.b = ngdVar2;
                    ngdVar = ngdVar2;
                }
                int i8 = 0;
                for (Object obj : ngdVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                cmd cmdVar = (cmd) this.b;
                if (cmdVar == null) {
                    mmd mmdVar = (mmd) this;
                    cmd cmdVar2 = new cmd(mmdVar, mmdVar.e);
                    this.b = cmdVar2;
                    cmdVar = cmdVar2;
                }
                int i9 = 0;
                for (Object obj2 : cmdVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                rnd rndVar = (rnd) this.b;
                if (rndVar == null) {
                    god godVar = (god) this;
                    rnd rndVar2 = new rnd(godVar, godVar.e);
                    this.b = rndVar2;
                    rndVar = rndVar2;
                }
                int i10 = 0;
                for (Object obj3 : rndVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                bqd bqdVar = (bqd) this.b;
                if (bqdVar == null) {
                    qqd qqdVar = (qqd) this;
                    bqd bqdVar2 = new bqd(qqdVar, qqdVar.f, qqdVar.h);
                    this.b = bqdVar2;
                    bqdVar = bqdVar2;
                }
                int i11 = 0;
                for (Object obj4 : bqdVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                vde vdeVar = (vde) this.b;
                if (vdeVar == null) {
                    afe afeVar = (afe) this;
                    vde vdeVar2 = new vde(afeVar, afeVar.f, afeVar.h);
                    this.b = vdeVar2;
                    vdeVar = vdeVar2;
                }
                int i12 = 0;
                for (Object obj5 : vdeVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                uof uofVar = (uof) this.b;
                if (uofVar == null) {
                    zpf zpfVar = (zpf) this;
                    uof uofVar2 = new uof(zpfVar, zpfVar.e);
                    this.b = uofVar2;
                    uofVar = uofVar2;
                }
                int i13 = 0;
                for (Object obj6 : uofVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                edd eddVar = (edd) this.b;
                if (eddVar == null) {
                    eed eedVar = (eed) this;
                    edd eddVar2 = new edd(eedVar, eedVar.e);
                    this.b = eddVar2;
                    eddVar = eddVar2;
                }
                int i14 = 0;
                for (Object obj7 : eddVar) {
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
                if (((xgd) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((qqd) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((afe) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                pgd pgdVar = (pgd) this.c;
                if (pgdVar == null) {
                    xgd xgdVar = (xgd) this;
                    pgd pgdVar2 = new pgd(xgdVar, new ugd(0, xgdVar.h, xgdVar.f));
                    this.c = pgdVar2;
                    return pgdVar2;
                }
                return pgdVar;
            case 1:
                gmd gmdVar = (gmd) this.c;
                if (gmdVar == null) {
                    mmd mmdVar = (mmd) this;
                    gmd gmdVar2 = new gmd(mmdVar, new jmd(0, mmdVar.e));
                    this.c = gmdVar2;
                    return gmdVar2;
                }
                return gmdVar;
            case 2:
                wnd wndVar = (wnd) this.c;
                if (wndVar == null) {
                    god godVar = (god) this;
                    wnd wndVar2 = new wnd(godVar, new aod(0, godVar.e));
                    this.c = wndVar2;
                    return wndVar2;
                }
                return wndVar;
            case 3:
                hqd hqdVar = (hqd) this.c;
                if (hqdVar == null) {
                    qqd qqdVar = (qqd) this;
                    hqd hqdVar2 = new hqd(qqdVar, new kqd(0, qqdVar.h, qqdVar.f));
                    this.c = hqdVar2;
                    return hqdVar2;
                }
                return hqdVar;
            case 4:
                nee neeVar = (nee) this.c;
                if (neeVar == null) {
                    afe afeVar = (afe) this;
                    nee neeVar2 = new nee(afeVar, new tee(0, afeVar.h, afeVar.f));
                    this.c = neeVar2;
                    return neeVar2;
                }
                return neeVar;
            case 5:
                jpf jpfVar = (jpf) this.c;
                if (jpfVar == null) {
                    zpf zpfVar = (zpf) this;
                    jpf jpfVar2 = new jpf(zpfVar, new spf(0, zpfVar.e));
                    this.c = jpfVar2;
                    return jpfVar2;
                }
                return jpfVar;
            default:
                sdd sddVar = (sdd) this.c;
                if (sddVar == null) {
                    eed eedVar = (eed) this;
                    sdd sddVar2 = new sdd(eedVar, new udd(0, eedVar.e));
                    this.c = sddVar2;
                    return sddVar2;
                }
                return sddVar;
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
                int i = ((xgd) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((ngd) entrySet()).iterator();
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
                no5.i(mk9.k(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((cmd) entrySet()).iterator();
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
                Iterator it3 = ((rnd) entrySet()).iterator();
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
                int i2 = ((qqd) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((bqd) entrySet()).iterator();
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
                no5.i(mk9.k(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((afe) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((vde) entrySet()).iterator();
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
                no5.i(mk9.k(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((uof) entrySet()).iterator();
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
                Iterator it7 = ((edd) entrySet()).iterator();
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
                ugd ugdVar = (ugd) this.d;
                if (ugdVar == null) {
                    xgd xgdVar = (xgd) this;
                    ugd ugdVar2 = new ugd(1, xgdVar.h, xgdVar.f);
                    this.d = ugdVar2;
                    return ugdVar2;
                }
                return ugdVar;
            case 1:
                jmd jmdVar = (jmd) this.d;
                if (jmdVar == null) {
                    jmd jmdVar2 = new jmd(1, ((mmd) this).e);
                    this.d = jmdVar2;
                    return jmdVar2;
                }
                return jmdVar;
            case 2:
                aod aodVar = (aod) this.d;
                if (aodVar == null) {
                    aod aodVar2 = new aod(1, ((god) this).e);
                    this.d = aodVar2;
                    return aodVar2;
                }
                return aodVar;
            case 3:
                kqd kqdVar = (kqd) this.d;
                if (kqdVar == null) {
                    qqd qqdVar = (qqd) this;
                    kqd kqdVar2 = new kqd(1, qqdVar.h, qqdVar.f);
                    this.d = kqdVar2;
                    return kqdVar2;
                }
                return kqdVar;
            case 4:
                tee teeVar = (tee) this.d;
                if (teeVar == null) {
                    afe afeVar = (afe) this;
                    tee teeVar2 = new tee(1, afeVar.h, afeVar.f);
                    this.d = teeVar2;
                    return teeVar2;
                }
                return teeVar;
            case 5:
                spf spfVar = (spf) this.d;
                if (spfVar == null) {
                    spf spfVar2 = new spf(1, ((zpf) this).e);
                    this.d = spfVar2;
                    return spfVar2;
                }
                return spfVar;
            default:
                udd uddVar = (udd) this.d;
                if (uddVar == null) {
                    udd uddVar2 = new udd(1, ((eed) this).e);
                    this.d = uddVar2;
                    return uddVar2;
                }
                return uddVar;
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
