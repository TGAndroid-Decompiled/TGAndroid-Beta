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
public abstract class and implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public and(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.and.b(java.util.Set):void");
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
                nod nodVar = (nod) this.d;
                if (nodVar == null) {
                    qod qodVar = (qod) this;
                    nod nodVar2 = new nod(1, qodVar.h, qodVar.f);
                    this.d = nodVar2;
                    nodVar = nodVar2;
                }
                return nodVar.contains(obj);
            case 1:
                dud dudVar = (dud) this.d;
                if (dudVar == null) {
                    dud dudVar2 = new dud(1, ((gud) this).e);
                    this.d = dudVar2;
                    dudVar = dudVar2;
                }
                return dudVar.contains(obj);
            case 2:
                tvd tvdVar = (tvd) this.d;
                if (tvdVar == null) {
                    tvd tvdVar2 = new tvd(1, ((zvd) this).e);
                    this.d = tvdVar2;
                    tvdVar = tvdVar2;
                }
                return tvdVar.contains(obj);
            case 3:
                eyd eydVar = (eyd) this.d;
                if (eydVar == null) {
                    kyd kydVar = (kyd) this;
                    eyd eydVar2 = new eyd(1, kydVar.h, kydVar.f);
                    this.d = eydVar2;
                    eydVar = eydVar2;
                }
                return eydVar.contains(obj);
            case 4:
                mme mmeVar = (mme) this.d;
                if (mmeVar == null) {
                    sme smeVar = (sme) this;
                    mme mmeVar2 = new mme(1, smeVar.h, smeVar.f);
                    this.d = mmeVar2;
                    mmeVar = mmeVar2;
                }
                return mmeVar.contains(obj);
            case 5:
                lxf lxfVar = (lxf) this.d;
                if (lxfVar == null) {
                    lxf lxfVar2 = new lxf(1, ((sxf) this).e);
                    this.d = lxfVar2;
                    lxfVar = lxfVar2;
                }
                return lxfVar.contains(obj);
            default:
                nld nldVar = (nld) this.d;
                if (nldVar == null) {
                    nld nldVar2 = new nld(1, ((xld) this).e);
                    this.d = nldVar2;
                    nldVar = nldVar2;
                }
                return nldVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                god godVar = (god) this.b;
                if (godVar == null) {
                    qod qodVar = (qod) this;
                    god godVar2 = new god(qodVar, qodVar.f, qodVar.h);
                    this.b = godVar2;
                    return godVar2;
                }
                return godVar;
            case 1:
                wtd wtdVar = (wtd) this.b;
                if (wtdVar == null) {
                    gud gudVar = (gud) this;
                    wtd wtdVar2 = new wtd(gudVar, gudVar.e);
                    this.b = wtdVar2;
                    return wtdVar2;
                }
                return wtdVar;
            case 2:
                kvd kvdVar = (kvd) this.b;
                if (kvdVar == null) {
                    zvd zvdVar = (zvd) this;
                    kvd kvdVar2 = new kvd(zvdVar, zvdVar.e);
                    this.b = kvdVar2;
                    return kvdVar2;
                }
                return kvdVar;
            case 3:
                uxd uxdVar = (uxd) this.b;
                if (uxdVar == null) {
                    kyd kydVar = (kyd) this;
                    uxd uxdVar2 = new uxd(kydVar, kydVar.f, kydVar.h);
                    this.b = uxdVar2;
                    return uxdVar2;
                }
                return uxdVar;
            case 4:
                nle nleVar = (nle) this.b;
                if (nleVar == null) {
                    sme smeVar = (sme) this;
                    nle nleVar2 = new nle(smeVar, smeVar.f, smeVar.h);
                    this.b = nleVar2;
                    return nleVar2;
                }
                return nleVar;
            case 5:
                nwf nwfVar = (nwf) this.b;
                if (nwfVar == null) {
                    sxf sxfVar = (sxf) this;
                    nwf nwfVar2 = new nwf(sxfVar, sxfVar.e);
                    this.b = nwfVar2;
                    return nwfVar2;
                }
                return nwfVar;
            default:
                xkd xkdVar = (xkd) this.b;
                if (xkdVar == null) {
                    xld xldVar = (xld) this;
                    xkd xkdVar2 = new xkd(xldVar, xldVar.e);
                    this.b = xkdVar2;
                    return xkdVar2;
                }
                return xkdVar;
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
                god godVar = (god) this.b;
                if (godVar == null) {
                    qod qodVar = (qod) this;
                    god godVar2 = new god(qodVar, qodVar.f, qodVar.h);
                    this.b = godVar2;
                    godVar = godVar2;
                }
                int i8 = 0;
                for (Object obj : godVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                wtd wtdVar = (wtd) this.b;
                if (wtdVar == null) {
                    gud gudVar = (gud) this;
                    wtd wtdVar2 = new wtd(gudVar, gudVar.e);
                    this.b = wtdVar2;
                    wtdVar = wtdVar2;
                }
                int i9 = 0;
                for (Object obj2 : wtdVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                kvd kvdVar = (kvd) this.b;
                if (kvdVar == null) {
                    zvd zvdVar = (zvd) this;
                    kvd kvdVar2 = new kvd(zvdVar, zvdVar.e);
                    this.b = kvdVar2;
                    kvdVar = kvdVar2;
                }
                int i10 = 0;
                for (Object obj3 : kvdVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                uxd uxdVar = (uxd) this.b;
                if (uxdVar == null) {
                    kyd kydVar = (kyd) this;
                    uxd uxdVar2 = new uxd(kydVar, kydVar.f, kydVar.h);
                    this.b = uxdVar2;
                    uxdVar = uxdVar2;
                }
                int i11 = 0;
                for (Object obj4 : uxdVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                nle nleVar = (nle) this.b;
                if (nleVar == null) {
                    sme smeVar = (sme) this;
                    nle nleVar2 = new nle(smeVar, smeVar.f, smeVar.h);
                    this.b = nleVar2;
                    nleVar = nleVar2;
                }
                int i12 = 0;
                for (Object obj5 : nleVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                nwf nwfVar = (nwf) this.b;
                if (nwfVar == null) {
                    sxf sxfVar = (sxf) this;
                    nwf nwfVar2 = new nwf(sxfVar, sxfVar.e);
                    this.b = nwfVar2;
                    nwfVar = nwfVar2;
                }
                int i13 = 0;
                for (Object obj6 : nwfVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                xkd xkdVar = (xkd) this.b;
                if (xkdVar == null) {
                    xld xldVar = (xld) this;
                    xkd xkdVar2 = new xkd(xldVar, xldVar.e);
                    this.b = xkdVar2;
                    xkdVar = xkdVar2;
                }
                int i14 = 0;
                for (Object obj7 : xkdVar) {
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
                if (((qod) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((kyd) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((sme) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                iod iodVar = (iod) this.c;
                if (iodVar == null) {
                    qod qodVar = (qod) this;
                    iod iodVar2 = new iod(qodVar, new nod(0, qodVar.h, qodVar.f));
                    this.c = iodVar2;
                    return iodVar2;
                }
                return iodVar;
            case 1:
                aud audVar = (aud) this.c;
                if (audVar == null) {
                    gud gudVar = (gud) this;
                    aud audVar2 = new aud(gudVar, new dud(0, gudVar.e));
                    this.c = audVar2;
                    return audVar2;
                }
                return audVar;
            case 2:
                pvd pvdVar = (pvd) this.c;
                if (pvdVar == null) {
                    zvd zvdVar = (zvd) this;
                    pvd pvdVar2 = new pvd(zvdVar, new tvd(0, zvdVar.e));
                    this.c = pvdVar2;
                    return pvdVar2;
                }
                return pvdVar;
            case 3:
                ayd aydVar = (ayd) this.c;
                if (aydVar == null) {
                    kyd kydVar = (kyd) this;
                    ayd aydVar2 = new ayd(kydVar, new eyd(0, kydVar.h, kydVar.f));
                    this.c = aydVar2;
                    return aydVar2;
                }
                return aydVar;
            case 4:
                gme gmeVar = (gme) this.c;
                if (gmeVar == null) {
                    sme smeVar = (sme) this;
                    gme gmeVar2 = new gme(smeVar, new mme(0, smeVar.h, smeVar.f));
                    this.c = gmeVar2;
                    return gmeVar2;
                }
                return gmeVar;
            case 5:
                cxf cxfVar = (cxf) this.c;
                if (cxfVar == null) {
                    sxf sxfVar = (sxf) this;
                    cxf cxfVar2 = new cxf(sxfVar, new lxf(0, sxfVar.e));
                    this.c = cxfVar2;
                    return cxfVar2;
                }
                return cxfVar;
            default:
                lld lldVar = (lld) this.c;
                if (lldVar == null) {
                    xld xldVar = (xld) this;
                    lld lldVar2 = new lld(xldVar, new nld(0, xldVar.e));
                    this.c = lldVar2;
                    return lldVar2;
                }
                return lldVar;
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
                int i = ((qod) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((god) entrySet()).iterator();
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
                hi6.j(qs9.j(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((wtd) entrySet()).iterator();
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
                Iterator it3 = ((kvd) entrySet()).iterator();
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
                int i2 = ((kyd) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((uxd) entrySet()).iterator();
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
                hi6.j(qs9.j(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((sme) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((nle) entrySet()).iterator();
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
                hi6.j(qs9.j(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((nwf) entrySet()).iterator();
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
                Iterator it7 = ((xkd) entrySet()).iterator();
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
                nod nodVar = (nod) this.d;
                if (nodVar == null) {
                    qod qodVar = (qod) this;
                    nod nodVar2 = new nod(1, qodVar.h, qodVar.f);
                    this.d = nodVar2;
                    return nodVar2;
                }
                return nodVar;
            case 1:
                dud dudVar = (dud) this.d;
                if (dudVar == null) {
                    dud dudVar2 = new dud(1, ((gud) this).e);
                    this.d = dudVar2;
                    return dudVar2;
                }
                return dudVar;
            case 2:
                tvd tvdVar = (tvd) this.d;
                if (tvdVar == null) {
                    tvd tvdVar2 = new tvd(1, ((zvd) this).e);
                    this.d = tvdVar2;
                    return tvdVar2;
                }
                return tvdVar;
            case 3:
                eyd eydVar = (eyd) this.d;
                if (eydVar == null) {
                    kyd kydVar = (kyd) this;
                    eyd eydVar2 = new eyd(1, kydVar.h, kydVar.f);
                    this.d = eydVar2;
                    return eydVar2;
                }
                return eydVar;
            case 4:
                mme mmeVar = (mme) this.d;
                if (mmeVar == null) {
                    sme smeVar = (sme) this;
                    mme mmeVar2 = new mme(1, smeVar.h, smeVar.f);
                    this.d = mmeVar2;
                    return mmeVar2;
                }
                return mmeVar;
            case 5:
                lxf lxfVar = (lxf) this.d;
                if (lxfVar == null) {
                    lxf lxfVar2 = new lxf(1, ((sxf) this).e);
                    this.d = lxfVar2;
                    return lxfVar2;
                }
                return lxfVar;
            default:
                nld nldVar = (nld) this.d;
                if (nldVar == null) {
                    nld nldVar2 = new nld(1, ((xld) this).e);
                    this.d = nldVar2;
                    return nldVar2;
                }
                return nldVar;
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
