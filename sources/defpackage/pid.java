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
public abstract class pid implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public pid(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pid.b(java.util.Set):void");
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
                ckd ckdVar = (ckd) this.d;
                if (ckdVar == null) {
                    fkd fkdVar = (fkd) this;
                    ckd ckdVar2 = new ckd(1, fkdVar.h, fkdVar.f);
                    this.d = ckdVar2;
                    ckdVar = ckdVar2;
                }
                return ckdVar.contains(obj);
            case 1:
                tpd tpdVar = (tpd) this.d;
                if (tpdVar == null) {
                    tpd tpdVar2 = new tpd(1, ((wpd) this).e);
                    this.d = tpdVar2;
                    tpdVar = tpdVar2;
                }
                return tpdVar.contains(obj);
            case 2:
                jrd jrdVar = (jrd) this.d;
                if (jrdVar == null) {
                    jrd jrdVar2 = new jrd(1, ((prd) this).e);
                    this.d = jrdVar2;
                    jrdVar = jrdVar2;
                }
                return jrdVar.contains(obj);
            case 3:
                ttd ttdVar = (ttd) this.d;
                if (ttdVar == null) {
                    ztd ztdVar = (ztd) this;
                    ttd ttdVar2 = new ttd(1, ztdVar.h, ztdVar.f);
                    this.d = ttdVar2;
                    ttdVar = ttdVar2;
                }
                return ttdVar.contains(obj);
            case 4:
                bie bieVar = (bie) this.d;
                if (bieVar == null) {
                    hie hieVar = (hie) this;
                    bie bieVar2 = new bie(1, hieVar.h, hieVar.f);
                    this.d = bieVar2;
                    bieVar = bieVar2;
                }
                return bieVar.contains(obj);
            case 5:
                atf atfVar = (atf) this.d;
                if (atfVar == null) {
                    atf atfVar2 = new atf(1, ((htf) this).e);
                    this.d = atfVar2;
                    atfVar = atfVar2;
                }
                return atfVar.contains(obj);
            default:
                chd chdVar = (chd) this.d;
                if (chdVar == null) {
                    chd chdVar2 = new chd(1, ((mhd) this).e);
                    this.d = chdVar2;
                    chdVar = chdVar2;
                }
                return chdVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                vjd vjdVar = (vjd) this.b;
                if (vjdVar == null) {
                    fkd fkdVar = (fkd) this;
                    vjd vjdVar2 = new vjd(fkdVar, fkdVar.f, fkdVar.h);
                    this.b = vjdVar2;
                    return vjdVar2;
                }
                return vjdVar;
            case 1:
                mpd mpdVar = (mpd) this.b;
                if (mpdVar == null) {
                    wpd wpdVar = (wpd) this;
                    mpd mpdVar2 = new mpd(wpdVar, wpdVar.e);
                    this.b = mpdVar2;
                    return mpdVar2;
                }
                return mpdVar;
            case 2:
                ard ardVar = (ard) this.b;
                if (ardVar == null) {
                    prd prdVar = (prd) this;
                    ard ardVar2 = new ard(prdVar, prdVar.e);
                    this.b = ardVar2;
                    return ardVar2;
                }
                return ardVar;
            case 3:
                ktd ktdVar = (ktd) this.b;
                if (ktdVar == null) {
                    ztd ztdVar = (ztd) this;
                    ktd ktdVar2 = new ktd(ztdVar, ztdVar.f, ztdVar.h);
                    this.b = ktdVar2;
                    return ktdVar2;
                }
                return ktdVar;
            case 4:
                che cheVar = (che) this.b;
                if (cheVar == null) {
                    hie hieVar = (hie) this;
                    che cheVar2 = new che(hieVar, hieVar.f, hieVar.h);
                    this.b = cheVar2;
                    return cheVar2;
                }
                return cheVar;
            case 5:
                csf csfVar = (csf) this.b;
                if (csfVar == null) {
                    htf htfVar = (htf) this;
                    csf csfVar2 = new csf(htfVar, htfVar.e);
                    this.b = csfVar2;
                    return csfVar2;
                }
                return csfVar;
            default:
                mgd mgdVar = (mgd) this.b;
                if (mgdVar == null) {
                    mhd mhdVar = (mhd) this;
                    mgd mgdVar2 = new mgd(mhdVar, mhdVar.e);
                    this.b = mgdVar2;
                    return mgdVar2;
                }
                return mgdVar;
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
                vjd vjdVar = (vjd) this.b;
                if (vjdVar == null) {
                    fkd fkdVar = (fkd) this;
                    vjd vjdVar2 = new vjd(fkdVar, fkdVar.f, fkdVar.h);
                    this.b = vjdVar2;
                    vjdVar = vjdVar2;
                }
                int i8 = 0;
                for (Object obj : vjdVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                mpd mpdVar = (mpd) this.b;
                if (mpdVar == null) {
                    wpd wpdVar = (wpd) this;
                    mpd mpdVar2 = new mpd(wpdVar, wpdVar.e);
                    this.b = mpdVar2;
                    mpdVar = mpdVar2;
                }
                int i9 = 0;
                for (Object obj2 : mpdVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                ard ardVar = (ard) this.b;
                if (ardVar == null) {
                    prd prdVar = (prd) this;
                    ard ardVar2 = new ard(prdVar, prdVar.e);
                    this.b = ardVar2;
                    ardVar = ardVar2;
                }
                int i10 = 0;
                for (Object obj3 : ardVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                ktd ktdVar = (ktd) this.b;
                if (ktdVar == null) {
                    ztd ztdVar = (ztd) this;
                    ktd ktdVar2 = new ktd(ztdVar, ztdVar.f, ztdVar.h);
                    this.b = ktdVar2;
                    ktdVar = ktdVar2;
                }
                int i11 = 0;
                for (Object obj4 : ktdVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                che cheVar = (che) this.b;
                if (cheVar == null) {
                    hie hieVar = (hie) this;
                    che cheVar2 = new che(hieVar, hieVar.f, hieVar.h);
                    this.b = cheVar2;
                    cheVar = cheVar2;
                }
                int i12 = 0;
                for (Object obj5 : cheVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                csf csfVar = (csf) this.b;
                if (csfVar == null) {
                    htf htfVar = (htf) this;
                    csf csfVar2 = new csf(htfVar, htfVar.e);
                    this.b = csfVar2;
                    csfVar = csfVar2;
                }
                int i13 = 0;
                for (Object obj6 : csfVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                mgd mgdVar = (mgd) this.b;
                if (mgdVar == null) {
                    mhd mhdVar = (mhd) this;
                    mgd mgdVar2 = new mgd(mhdVar, mhdVar.e);
                    this.b = mgdVar2;
                    mgdVar = mgdVar2;
                }
                int i14 = 0;
                for (Object obj7 : mgdVar) {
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
                if (((fkd) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((ztd) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((hie) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                xjd xjdVar = (xjd) this.c;
                if (xjdVar == null) {
                    fkd fkdVar = (fkd) this;
                    xjd xjdVar2 = new xjd(fkdVar, new ckd(0, fkdVar.h, fkdVar.f));
                    this.c = xjdVar2;
                    return xjdVar2;
                }
                return xjdVar;
            case 1:
                qpd qpdVar = (qpd) this.c;
                if (qpdVar == null) {
                    wpd wpdVar = (wpd) this;
                    qpd qpdVar2 = new qpd(wpdVar, new tpd(0, wpdVar.e));
                    this.c = qpdVar2;
                    return qpdVar2;
                }
                return qpdVar;
            case 2:
                frd frdVar = (frd) this.c;
                if (frdVar == null) {
                    prd prdVar = (prd) this;
                    frd frdVar2 = new frd(prdVar, new jrd(0, prdVar.e));
                    this.c = frdVar2;
                    return frdVar2;
                }
                return frdVar;
            case 3:
                qtd qtdVar = (qtd) this.c;
                if (qtdVar == null) {
                    ztd ztdVar = (ztd) this;
                    qtd qtdVar2 = new qtd(ztdVar, new ttd(0, ztdVar.h, ztdVar.f));
                    this.c = qtdVar2;
                    return qtdVar2;
                }
                return qtdVar;
            case 4:
                vhe vheVar = (vhe) this.c;
                if (vheVar == null) {
                    hie hieVar = (hie) this;
                    vhe vheVar2 = new vhe(hieVar, new bie(0, hieVar.h, hieVar.f));
                    this.c = vheVar2;
                    return vheVar2;
                }
                return vheVar;
            case 5:
                rsf rsfVar = (rsf) this.c;
                if (rsfVar == null) {
                    htf htfVar = (htf) this;
                    rsf rsfVar2 = new rsf(htfVar, new atf(0, htfVar.e));
                    this.c = rsfVar2;
                    return rsfVar2;
                }
                return rsfVar;
            default:
                ahd ahdVar = (ahd) this.c;
                if (ahdVar == null) {
                    mhd mhdVar = (mhd) this;
                    ahd ahdVar2 = new ahd(mhdVar, new chd(0, mhdVar.e));
                    this.c = ahdVar2;
                    return ahdVar2;
                }
                return ahdVar;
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
                int i = ((fkd) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((vjd) entrySet()).iterator();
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
                pf6.i(ep9.j(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((mpd) entrySet()).iterator();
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
                Iterator it3 = ((ard) entrySet()).iterator();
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
                int i2 = ((ztd) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((ktd) entrySet()).iterator();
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
                pf6.i(ep9.j(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((hie) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((che) entrySet()).iterator();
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
                pf6.i(ep9.j(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((csf) entrySet()).iterator();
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
                Iterator it7 = ((mgd) entrySet()).iterator();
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
                ckd ckdVar = (ckd) this.d;
                if (ckdVar == null) {
                    fkd fkdVar = (fkd) this;
                    ckd ckdVar2 = new ckd(1, fkdVar.h, fkdVar.f);
                    this.d = ckdVar2;
                    return ckdVar2;
                }
                return ckdVar;
            case 1:
                tpd tpdVar = (tpd) this.d;
                if (tpdVar == null) {
                    tpd tpdVar2 = new tpd(1, ((wpd) this).e);
                    this.d = tpdVar2;
                    return tpdVar2;
                }
                return tpdVar;
            case 2:
                jrd jrdVar = (jrd) this.d;
                if (jrdVar == null) {
                    jrd jrdVar2 = new jrd(1, ((prd) this).e);
                    this.d = jrdVar2;
                    return jrdVar2;
                }
                return jrdVar;
            case 3:
                ttd ttdVar = (ttd) this.d;
                if (ttdVar == null) {
                    ztd ztdVar = (ztd) this;
                    ttd ttdVar2 = new ttd(1, ztdVar.h, ztdVar.f);
                    this.d = ttdVar2;
                    return ttdVar2;
                }
                return ttdVar;
            case 4:
                bie bieVar = (bie) this.d;
                if (bieVar == null) {
                    hie hieVar = (hie) this;
                    bie bieVar2 = new bie(1, hieVar.h, hieVar.f);
                    this.d = bieVar2;
                    return bieVar2;
                }
                return bieVar;
            case 5:
                atf atfVar = (atf) this.d;
                if (atfVar == null) {
                    atf atfVar2 = new atf(1, ((htf) this).e);
                    this.d = atfVar2;
                    return atfVar2;
                }
                return atfVar;
            default:
                chd chdVar = (chd) this.d;
                if (chdVar == null) {
                    chd chdVar2 = new chd(1, ((mhd) this).e);
                    this.d = chdVar2;
                    return chdVar2;
                }
                return chdVar;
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
