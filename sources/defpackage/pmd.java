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
public abstract class pmd implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public pmd(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pmd.b(java.util.Set):void");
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
                cod codVar = (cod) this.d;
                if (codVar == null) {
                    fod fodVar = (fod) this;
                    cod codVar2 = new cod(1, fodVar.h, fodVar.f);
                    this.d = codVar2;
                    codVar = codVar2;
                }
                return codVar.contains(obj);
            case 1:
                rtd rtdVar = (rtd) this.d;
                if (rtdVar == null) {
                    rtd rtdVar2 = new rtd(1, ((utd) this).e);
                    this.d = rtdVar2;
                    rtdVar = rtdVar2;
                }
                return rtdVar.contains(obj);
            case 2:
                hvd hvdVar = (hvd) this.d;
                if (hvdVar == null) {
                    hvd hvdVar2 = new hvd(1, ((nvd) this).e);
                    this.d = hvdVar2;
                    hvdVar = hvdVar2;
                }
                return hvdVar.contains(obj);
            case 3:
                sxd sxdVar = (sxd) this.d;
                if (sxdVar == null) {
                    yxd yxdVar = (yxd) this;
                    sxd sxdVar2 = new sxd(1, yxdVar.h, yxdVar.f);
                    this.d = sxdVar2;
                    sxdVar = sxdVar2;
                }
                return sxdVar.contains(obj);
            case 4:
                ame ameVar = (ame) this.d;
                if (ameVar == null) {
                    gme gmeVar = (gme) this;
                    ame ameVar2 = new ame(1, gmeVar.h, gmeVar.f);
                    this.d = ameVar2;
                    ameVar = ameVar2;
                }
                return ameVar.contains(obj);
            case 5:
                zwf zwfVar = (zwf) this.d;
                if (zwfVar == null) {
                    zwf zwfVar2 = new zwf(1, ((gxf) this).e);
                    this.d = zwfVar2;
                    zwfVar = zwfVar2;
                }
                return zwfVar.contains(obj);
            default:
                cld cldVar = (cld) this.d;
                if (cldVar == null) {
                    cld cldVar2 = new cld(1, ((mld) this).e);
                    this.d = cldVar2;
                    cldVar = cldVar2;
                }
                return cldVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                vnd vndVar = (vnd) this.b;
                if (vndVar == null) {
                    fod fodVar = (fod) this;
                    vnd vndVar2 = new vnd(fodVar, fodVar.f, fodVar.h);
                    this.b = vndVar2;
                    return vndVar2;
                }
                return vndVar;
            case 1:
                ktd ktdVar = (ktd) this.b;
                if (ktdVar == null) {
                    utd utdVar = (utd) this;
                    ktd ktdVar2 = new ktd(utdVar, utdVar.e);
                    this.b = ktdVar2;
                    return ktdVar2;
                }
                return ktdVar;
            case 2:
                yud yudVar = (yud) this.b;
                if (yudVar == null) {
                    nvd nvdVar = (nvd) this;
                    yud yudVar2 = new yud(nvdVar, nvdVar.e);
                    this.b = yudVar2;
                    return yudVar2;
                }
                return yudVar;
            case 3:
                ixd ixdVar = (ixd) this.b;
                if (ixdVar == null) {
                    yxd yxdVar = (yxd) this;
                    ixd ixdVar2 = new ixd(yxdVar, yxdVar.f, yxdVar.h);
                    this.b = ixdVar2;
                    return ixdVar2;
                }
                return ixdVar;
            case 4:
                ble bleVar = (ble) this.b;
                if (bleVar == null) {
                    gme gmeVar = (gme) this;
                    ble bleVar2 = new ble(gmeVar, gmeVar.f, gmeVar.h);
                    this.b = bleVar2;
                    return bleVar2;
                }
                return bleVar;
            case 5:
                bwf bwfVar = (bwf) this.b;
                if (bwfVar == null) {
                    gxf gxfVar = (gxf) this;
                    bwf bwfVar2 = new bwf(gxfVar, gxfVar.e);
                    this.b = bwfVar2;
                    return bwfVar2;
                }
                return bwfVar;
            default:
                mkd mkdVar = (mkd) this.b;
                if (mkdVar == null) {
                    mld mldVar = (mld) this;
                    mkd mkdVar2 = new mkd(mldVar, mldVar.e);
                    this.b = mkdVar2;
                    return mkdVar2;
                }
                return mkdVar;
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
                vnd vndVar = (vnd) this.b;
                if (vndVar == null) {
                    fod fodVar = (fod) this;
                    vnd vndVar2 = new vnd(fodVar, fodVar.f, fodVar.h);
                    this.b = vndVar2;
                    vndVar = vndVar2;
                }
                int i8 = 0;
                for (Object obj : vndVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                ktd ktdVar = (ktd) this.b;
                if (ktdVar == null) {
                    utd utdVar = (utd) this;
                    ktd ktdVar2 = new ktd(utdVar, utdVar.e);
                    this.b = ktdVar2;
                    ktdVar = ktdVar2;
                }
                int i9 = 0;
                for (Object obj2 : ktdVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                yud yudVar = (yud) this.b;
                if (yudVar == null) {
                    nvd nvdVar = (nvd) this;
                    yud yudVar2 = new yud(nvdVar, nvdVar.e);
                    this.b = yudVar2;
                    yudVar = yudVar2;
                }
                int i10 = 0;
                for (Object obj3 : yudVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                ixd ixdVar = (ixd) this.b;
                if (ixdVar == null) {
                    yxd yxdVar = (yxd) this;
                    ixd ixdVar2 = new ixd(yxdVar, yxdVar.f, yxdVar.h);
                    this.b = ixdVar2;
                    ixdVar = ixdVar2;
                }
                int i11 = 0;
                for (Object obj4 : ixdVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                ble bleVar = (ble) this.b;
                if (bleVar == null) {
                    gme gmeVar = (gme) this;
                    ble bleVar2 = new ble(gmeVar, gmeVar.f, gmeVar.h);
                    this.b = bleVar2;
                    bleVar = bleVar2;
                }
                int i12 = 0;
                for (Object obj5 : bleVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                bwf bwfVar = (bwf) this.b;
                if (bwfVar == null) {
                    gxf gxfVar = (gxf) this;
                    bwf bwfVar2 = new bwf(gxfVar, gxfVar.e);
                    this.b = bwfVar2;
                    bwfVar = bwfVar2;
                }
                int i13 = 0;
                for (Object obj6 : bwfVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                mkd mkdVar = (mkd) this.b;
                if (mkdVar == null) {
                    mld mldVar = (mld) this;
                    mkd mkdVar2 = new mkd(mldVar, mldVar.e);
                    this.b = mkdVar2;
                    mkdVar = mkdVar2;
                }
                int i14 = 0;
                for (Object obj7 : mkdVar) {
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
                if (((fod) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((yxd) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((gme) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                xnd xndVar = (xnd) this.c;
                if (xndVar == null) {
                    fod fodVar = (fod) this;
                    xnd xndVar2 = new xnd(fodVar, new cod(0, fodVar.h, fodVar.f));
                    this.c = xndVar2;
                    return xndVar2;
                }
                return xndVar;
            case 1:
                otd otdVar = (otd) this.c;
                if (otdVar == null) {
                    utd utdVar = (utd) this;
                    otd otdVar2 = new otd(utdVar, new rtd(0, utdVar.e));
                    this.c = otdVar2;
                    return otdVar2;
                }
                return otdVar;
            case 2:
                dvd dvdVar = (dvd) this.c;
                if (dvdVar == null) {
                    nvd nvdVar = (nvd) this;
                    dvd dvdVar2 = new dvd(nvdVar, new hvd(0, nvdVar.e));
                    this.c = dvdVar2;
                    return dvdVar2;
                }
                return dvdVar;
            case 3:
                oxd oxdVar = (oxd) this.c;
                if (oxdVar == null) {
                    yxd yxdVar = (yxd) this;
                    oxd oxdVar2 = new oxd(yxdVar, new sxd(0, yxdVar.h, yxdVar.f));
                    this.c = oxdVar2;
                    return oxdVar2;
                }
                return oxdVar;
            case 4:
                ule uleVar = (ule) this.c;
                if (uleVar == null) {
                    gme gmeVar = (gme) this;
                    ule uleVar2 = new ule(gmeVar, new ame(0, gmeVar.h, gmeVar.f));
                    this.c = uleVar2;
                    return uleVar2;
                }
                return uleVar;
            case 5:
                qwf qwfVar = (qwf) this.c;
                if (qwfVar == null) {
                    gxf gxfVar = (gxf) this;
                    qwf qwfVar2 = new qwf(gxfVar, new zwf(0, gxfVar.e));
                    this.c = qwfVar2;
                    return qwfVar2;
                }
                return qwfVar;
            default:
                ald aldVar = (ald) this.c;
                if (aldVar == null) {
                    mld mldVar = (mld) this;
                    ald aldVar2 = new ald(mldVar, new cld(0, mldVar.e));
                    this.c = aldVar2;
                    return aldVar2;
                }
                return aldVar;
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
                int i = ((fod) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((vnd) entrySet()).iterator();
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
                ei6.j(ms9.j(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((ktd) entrySet()).iterator();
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
                Iterator it3 = ((yud) entrySet()).iterator();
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
                int i2 = ((yxd) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((ixd) entrySet()).iterator();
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
                ei6.j(ms9.j(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((gme) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((ble) entrySet()).iterator();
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
                ei6.j(ms9.j(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((bwf) entrySet()).iterator();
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
                Iterator it7 = ((mkd) entrySet()).iterator();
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
                cod codVar = (cod) this.d;
                if (codVar == null) {
                    fod fodVar = (fod) this;
                    cod codVar2 = new cod(1, fodVar.h, fodVar.f);
                    this.d = codVar2;
                    return codVar2;
                }
                return codVar;
            case 1:
                rtd rtdVar = (rtd) this.d;
                if (rtdVar == null) {
                    rtd rtdVar2 = new rtd(1, ((utd) this).e);
                    this.d = rtdVar2;
                    return rtdVar2;
                }
                return rtdVar;
            case 2:
                hvd hvdVar = (hvd) this.d;
                if (hvdVar == null) {
                    hvd hvdVar2 = new hvd(1, ((nvd) this).e);
                    this.d = hvdVar2;
                    return hvdVar2;
                }
                return hvdVar;
            case 3:
                sxd sxdVar = (sxd) this.d;
                if (sxdVar == null) {
                    yxd yxdVar = (yxd) this;
                    sxd sxdVar2 = new sxd(1, yxdVar.h, yxdVar.f);
                    this.d = sxdVar2;
                    return sxdVar2;
                }
                return sxdVar;
            case 4:
                ame ameVar = (ame) this.d;
                if (ameVar == null) {
                    gme gmeVar = (gme) this;
                    ame ameVar2 = new ame(1, gmeVar.h, gmeVar.f);
                    this.d = ameVar2;
                    return ameVar2;
                }
                return ameVar;
            case 5:
                zwf zwfVar = (zwf) this.d;
                if (zwfVar == null) {
                    zwf zwfVar2 = new zwf(1, ((gxf) this).e);
                    this.d = zwfVar2;
                    return zwfVar2;
                }
                return zwfVar;
            default:
                cld cldVar = (cld) this.d;
                if (cldVar == null) {
                    cld cldVar2 = new cld(1, ((mld) this).e);
                    this.d = cldVar2;
                    return cldVar2;
                }
                return cldVar;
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
