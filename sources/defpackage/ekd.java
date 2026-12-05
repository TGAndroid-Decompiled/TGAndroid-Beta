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
public abstract class ekd implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public ekd(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ekd.b(java.util.Set):void");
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
                sld sldVar = (sld) this.d;
                if (sldVar == null) {
                    vld vldVar = (vld) this;
                    sld sldVar2 = new sld(1, vldVar.h, vldVar.f);
                    this.d = sldVar2;
                    sldVar = sldVar2;
                }
                return sldVar.contains(obj);
            case 1:
                jrd jrdVar = (jrd) this.d;
                if (jrdVar == null) {
                    jrd jrdVar2 = new jrd(1, ((mrd) this).e);
                    this.d = jrdVar2;
                    jrdVar = jrdVar2;
                }
                return jrdVar.contains(obj);
            case 2:
                zsd zsdVar = (zsd) this.d;
                if (zsdVar == null) {
                    zsd zsdVar2 = new zsd(1, ((ftd) this).e);
                    this.d = zsdVar2;
                    zsdVar = zsdVar2;
                }
                return zsdVar.contains(obj);
            case 3:
                jvd jvdVar = (jvd) this.d;
                if (jvdVar == null) {
                    pvd pvdVar = (pvd) this;
                    jvd jvdVar2 = new jvd(1, pvdVar.h, pvdVar.f);
                    this.d = jvdVar2;
                    jvdVar = jvdVar2;
                }
                return jvdVar.contains(obj);
            case 4:
                qje qjeVar = (qje) this.d;
                if (qjeVar == null) {
                    wje wjeVar = (wje) this;
                    qje qjeVar2 = new qje(1, wjeVar.h, wjeVar.f);
                    this.d = qjeVar2;
                    qjeVar = qjeVar2;
                }
                return qjeVar.contains(obj);
            case 5:
                quf qufVar = (quf) this.d;
                if (qufVar == null) {
                    quf qufVar2 = new quf(1, ((xuf) this).e);
                    this.d = qufVar2;
                    qufVar = qufVar2;
                }
                return qufVar.contains(obj);
            default:
                rid ridVar = (rid) this.d;
                if (ridVar == null) {
                    rid ridVar2 = new rid(1, ((bjd) this).e);
                    this.d = ridVar2;
                    ridVar = ridVar2;
                }
                return ridVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                lld lldVar = (lld) this.b;
                if (lldVar == null) {
                    vld vldVar = (vld) this;
                    lld lldVar2 = new lld(vldVar, vldVar.f, vldVar.h);
                    this.b = lldVar2;
                    return lldVar2;
                }
                return lldVar;
            case 1:
                crd crdVar = (crd) this.b;
                if (crdVar == null) {
                    mrd mrdVar = (mrd) this;
                    crd crdVar2 = new crd(mrdVar, mrdVar.e);
                    this.b = crdVar2;
                    return crdVar2;
                }
                return crdVar;
            case 2:
                qsd qsdVar = (qsd) this.b;
                if (qsdVar == null) {
                    ftd ftdVar = (ftd) this;
                    qsd qsdVar2 = new qsd(ftdVar, ftdVar.e);
                    this.b = qsdVar2;
                    return qsdVar2;
                }
                return qsdVar;
            case 3:
                avd avdVar = (avd) this.b;
                if (avdVar == null) {
                    pvd pvdVar = (pvd) this;
                    avd avdVar2 = new avd(pvdVar, pvdVar.f, pvdVar.h);
                    this.b = avdVar2;
                    return avdVar2;
                }
                return avdVar;
            case 4:
                sie sieVar = (sie) this.b;
                if (sieVar == null) {
                    wje wjeVar = (wje) this;
                    sie sieVar2 = new sie(wjeVar, wjeVar.f, wjeVar.h);
                    this.b = sieVar2;
                    return sieVar2;
                }
                return sieVar;
            case 5:
                rtf rtfVar = (rtf) this.b;
                if (rtfVar == null) {
                    xuf xufVar = (xuf) this;
                    rtf rtfVar2 = new rtf(xufVar, xufVar.e);
                    this.b = rtfVar2;
                    return rtfVar2;
                }
                return rtfVar;
            default:
                bid bidVar = (bid) this.b;
                if (bidVar == null) {
                    bjd bjdVar = (bjd) this;
                    bid bidVar2 = new bid(bjdVar, bjdVar.e);
                    this.b = bidVar2;
                    return bidVar2;
                }
                return bidVar;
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
                lld lldVar = (lld) this.b;
                if (lldVar == null) {
                    vld vldVar = (vld) this;
                    lld lldVar2 = new lld(vldVar, vldVar.f, vldVar.h);
                    this.b = lldVar2;
                    lldVar = lldVar2;
                }
                int i8 = 0;
                for (Object obj : lldVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                crd crdVar = (crd) this.b;
                if (crdVar == null) {
                    mrd mrdVar = (mrd) this;
                    crd crdVar2 = new crd(mrdVar, mrdVar.e);
                    this.b = crdVar2;
                    crdVar = crdVar2;
                }
                int i9 = 0;
                for (Object obj2 : crdVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                qsd qsdVar = (qsd) this.b;
                if (qsdVar == null) {
                    ftd ftdVar = (ftd) this;
                    qsd qsdVar2 = new qsd(ftdVar, ftdVar.e);
                    this.b = qsdVar2;
                    qsdVar = qsdVar2;
                }
                int i10 = 0;
                for (Object obj3 : qsdVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                avd avdVar = (avd) this.b;
                if (avdVar == null) {
                    pvd pvdVar = (pvd) this;
                    avd avdVar2 = new avd(pvdVar, pvdVar.f, pvdVar.h);
                    this.b = avdVar2;
                    avdVar = avdVar2;
                }
                int i11 = 0;
                for (Object obj4 : avdVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                sie sieVar = (sie) this.b;
                if (sieVar == null) {
                    wje wjeVar = (wje) this;
                    sie sieVar2 = new sie(wjeVar, wjeVar.f, wjeVar.h);
                    this.b = sieVar2;
                    sieVar = sieVar2;
                }
                int i12 = 0;
                for (Object obj5 : sieVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                rtf rtfVar = (rtf) this.b;
                if (rtfVar == null) {
                    xuf xufVar = (xuf) this;
                    rtf rtfVar2 = new rtf(xufVar, xufVar.e);
                    this.b = rtfVar2;
                    rtfVar = rtfVar2;
                }
                int i13 = 0;
                for (Object obj6 : rtfVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                bid bidVar = (bid) this.b;
                if (bidVar == null) {
                    bjd bjdVar = (bjd) this;
                    bid bidVar2 = new bid(bjdVar, bjdVar.e);
                    this.b = bidVar2;
                    bidVar = bidVar2;
                }
                int i14 = 0;
                for (Object obj7 : bidVar) {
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
                if (((vld) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((pvd) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((wje) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                nld nldVar = (nld) this.c;
                if (nldVar == null) {
                    vld vldVar = (vld) this;
                    nld nldVar2 = new nld(vldVar, new sld(0, vldVar.h, vldVar.f));
                    this.c = nldVar2;
                    return nldVar2;
                }
                return nldVar;
            case 1:
                grd grdVar = (grd) this.c;
                if (grdVar == null) {
                    mrd mrdVar = (mrd) this;
                    grd grdVar2 = new grd(mrdVar, new jrd(0, mrdVar.e));
                    this.c = grdVar2;
                    return grdVar2;
                }
                return grdVar;
            case 2:
                vsd vsdVar = (vsd) this.c;
                if (vsdVar == null) {
                    ftd ftdVar = (ftd) this;
                    vsd vsdVar2 = new vsd(ftdVar, new zsd(0, ftdVar.e));
                    this.c = vsdVar2;
                    return vsdVar2;
                }
                return vsdVar;
            case 3:
                gvd gvdVar = (gvd) this.c;
                if (gvdVar == null) {
                    pvd pvdVar = (pvd) this;
                    gvd gvdVar2 = new gvd(pvdVar, new jvd(0, pvdVar.h, pvdVar.f));
                    this.c = gvdVar2;
                    return gvdVar2;
                }
                return gvdVar;
            case 4:
                kje kjeVar = (kje) this.c;
                if (kjeVar == null) {
                    wje wjeVar = (wje) this;
                    kje kjeVar2 = new kje(wjeVar, new qje(0, wjeVar.h, wjeVar.f));
                    this.c = kjeVar2;
                    return kjeVar2;
                }
                return kjeVar;
            case 5:
                huf hufVar = (huf) this.c;
                if (hufVar == null) {
                    xuf xufVar = (xuf) this;
                    huf hufVar2 = new huf(xufVar, new quf(0, xufVar.e));
                    this.c = hufVar2;
                    return hufVar2;
                }
                return hufVar;
            default:
                pid pidVar = (pid) this.c;
                if (pidVar == null) {
                    bjd bjdVar = (bjd) this;
                    pid pidVar2 = new pid(bjdVar, new rid(0, bjdVar.e));
                    this.c = pidVar2;
                    return pidVar2;
                }
                return pidVar;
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
                int i = ((vld) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((lld) entrySet()).iterator();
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
                zf6.i(io9.j(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((crd) entrySet()).iterator();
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
                Iterator it3 = ((qsd) entrySet()).iterator();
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
                int i2 = ((pvd) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((avd) entrySet()).iterator();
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
                zf6.i(io9.j(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((wje) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((sie) entrySet()).iterator();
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
                zf6.i(io9.j(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((rtf) entrySet()).iterator();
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
                Iterator it7 = ((bid) entrySet()).iterator();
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
                sld sldVar = (sld) this.d;
                if (sldVar == null) {
                    vld vldVar = (vld) this;
                    sld sldVar2 = new sld(1, vldVar.h, vldVar.f);
                    this.d = sldVar2;
                    return sldVar2;
                }
                return sldVar;
            case 1:
                jrd jrdVar = (jrd) this.d;
                if (jrdVar == null) {
                    jrd jrdVar2 = new jrd(1, ((mrd) this).e);
                    this.d = jrdVar2;
                    return jrdVar2;
                }
                return jrdVar;
            case 2:
                zsd zsdVar = (zsd) this.d;
                if (zsdVar == null) {
                    zsd zsdVar2 = new zsd(1, ((ftd) this).e);
                    this.d = zsdVar2;
                    return zsdVar2;
                }
                return zsdVar;
            case 3:
                jvd jvdVar = (jvd) this.d;
                if (jvdVar == null) {
                    pvd pvdVar = (pvd) this;
                    jvd jvdVar2 = new jvd(1, pvdVar.h, pvdVar.f);
                    this.d = jvdVar2;
                    return jvdVar2;
                }
                return jvdVar;
            case 4:
                qje qjeVar = (qje) this.d;
                if (qjeVar == null) {
                    wje wjeVar = (wje) this;
                    qje qjeVar2 = new qje(1, wjeVar.h, wjeVar.f);
                    this.d = qjeVar2;
                    return qjeVar2;
                }
                return qjeVar;
            case 5:
                quf qufVar = (quf) this.d;
                if (qufVar == null) {
                    quf qufVar2 = new quf(1, ((xuf) this).e);
                    this.d = qufVar2;
                    return qufVar2;
                }
                return qufVar;
            default:
                rid ridVar = (rid) this.d;
                if (ridVar == null) {
                    rid ridVar2 = new rid(1, ((bjd) this).e);
                    this.d = ridVar2;
                    return ridVar2;
                }
                return ridVar;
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
