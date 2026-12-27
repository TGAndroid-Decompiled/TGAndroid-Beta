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
public abstract class hjf implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public hjf(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hjf.b(java.util.Set):void");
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
                tkf tkfVar = (tkf) this.d;
                if (tkfVar == null) {
                    wkf wkfVar = (wkf) this;
                    tkf tkfVar2 = new tkf(1, wkfVar.h, wkfVar.f);
                    this.d = tkfVar2;
                    tkfVar = tkfVar2;
                }
                return tkfVar.contains(obj);
            case 1:
                hqf hqfVar = (hqf) this.d;
                if (hqfVar == null) {
                    hqf hqfVar2 = new hqf(1, ((kqf) this).e);
                    this.d = hqfVar2;
                    hqfVar = hqfVar2;
                }
                return hqfVar.contains(obj);
            case 2:
                yrf yrfVar = (yrf) this.d;
                if (yrfVar == null) {
                    yrf yrfVar2 = new yrf(1, ((esf) this).e);
                    this.d = yrfVar2;
                    yrfVar = yrfVar2;
                }
                return yrfVar.contains(obj);
            case 3:
                iuf iufVar = (iuf) this.d;
                if (iufVar == null) {
                    puf pufVar = (puf) this;
                    iuf iufVar2 = new iuf(1, pufVar.h, pufVar.f);
                    this.d = iufVar2;
                    iufVar = iufVar2;
                }
                return iufVar.contains(obj);
            case 4:
                oig oigVar = (oig) this.d;
                if (oigVar == null) {
                    uig uigVar = (uig) this;
                    oig oigVar2 = new oig(1, uigVar.h, uigVar.f);
                    this.d = oigVar2;
                    oigVar = oigVar2;
                }
                return oigVar.contains(obj);
            case 5:
                mth mthVar = (mth) this.d;
                if (mthVar == null) {
                    mth mthVar2 = new mth(1, ((tth) this).e);
                    this.d = mthVar2;
                    mthVar = mthVar2;
                }
                return mthVar.contains(obj);
            default:
                xhf xhfVar = (xhf) this.d;
                if (xhfVar == null) {
                    xhf xhfVar2 = new xhf(1, ((gif) this).e);
                    this.d = xhfVar2;
                    xhfVar = xhfVar2;
                }
                return xhfVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                nkf nkfVar = (nkf) this.b;
                if (nkfVar == null) {
                    wkf wkfVar = (wkf) this;
                    nkf nkfVar2 = new nkf(wkfVar, wkfVar.f, wkfVar.h);
                    this.b = nkfVar2;
                    return nkfVar2;
                }
                return nkfVar;
            case 1:
                aqf aqfVar = (aqf) this.b;
                if (aqfVar == null) {
                    kqf kqfVar = (kqf) this;
                    aqf aqfVar2 = new aqf(kqfVar, kqfVar.e);
                    this.b = aqfVar2;
                    return aqfVar2;
                }
                return aqfVar;
            case 2:
                prf prfVar = (prf) this.b;
                if (prfVar == null) {
                    esf esfVar = (esf) this;
                    prf prfVar2 = new prf(esfVar, esfVar.e);
                    this.b = prfVar2;
                    return prfVar2;
                }
                return prfVar;
            case 3:
                ztf ztfVar = (ztf) this.b;
                if (ztfVar == null) {
                    puf pufVar = (puf) this;
                    ztf ztfVar2 = new ztf(pufVar, pufVar.f, pufVar.h);
                    this.b = ztfVar2;
                    return ztfVar2;
                }
                return ztfVar;
            case 4:
                qhg qhgVar = (qhg) this.b;
                if (qhgVar == null) {
                    uig uigVar = (uig) this;
                    qhg qhgVar2 = new qhg(uigVar, uigVar.f, uigVar.h);
                    this.b = qhgVar2;
                    return qhgVar2;
                }
                return qhgVar;
            case 5:
                osh oshVar = (osh) this.b;
                if (oshVar == null) {
                    tth tthVar = (tth) this;
                    osh oshVar2 = new osh(tthVar, tthVar.e);
                    this.b = oshVar2;
                    return oshVar2;
                }
                return oshVar;
            default:
                hhf hhfVar = (hhf) this.b;
                if (hhfVar == null) {
                    gif gifVar = (gif) this;
                    hhf hhfVar2 = new hhf(gifVar, gifVar.e);
                    this.b = hhfVar2;
                    return hhfVar2;
                }
                return hhfVar;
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
                nkf nkfVar = (nkf) this.b;
                if (nkfVar == null) {
                    wkf wkfVar = (wkf) this;
                    nkf nkfVar2 = new nkf(wkfVar, wkfVar.f, wkfVar.h);
                    this.b = nkfVar2;
                    nkfVar = nkfVar2;
                }
                int i8 = 0;
                for (Object obj : nkfVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                aqf aqfVar = (aqf) this.b;
                if (aqfVar == null) {
                    kqf kqfVar = (kqf) this;
                    aqf aqfVar2 = new aqf(kqfVar, kqfVar.e);
                    this.b = aqfVar2;
                    aqfVar = aqfVar2;
                }
                int i9 = 0;
                for (Object obj2 : aqfVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                prf prfVar = (prf) this.b;
                if (prfVar == null) {
                    esf esfVar = (esf) this;
                    prf prfVar2 = new prf(esfVar, esfVar.e);
                    this.b = prfVar2;
                    prfVar = prfVar2;
                }
                int i10 = 0;
                for (Object obj3 : prfVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                ztf ztfVar = (ztf) this.b;
                if (ztfVar == null) {
                    puf pufVar = (puf) this;
                    ztf ztfVar2 = new ztf(pufVar, pufVar.f, pufVar.h);
                    this.b = ztfVar2;
                    ztfVar = ztfVar2;
                }
                int i11 = 0;
                for (Object obj4 : ztfVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                qhg qhgVar = (qhg) this.b;
                if (qhgVar == null) {
                    uig uigVar = (uig) this;
                    qhg qhgVar2 = new qhg(uigVar, uigVar.f, uigVar.h);
                    this.b = qhgVar2;
                    qhgVar = qhgVar2;
                }
                int i12 = 0;
                for (Object obj5 : qhgVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                osh oshVar = (osh) this.b;
                if (oshVar == null) {
                    tth tthVar = (tth) this;
                    osh oshVar2 = new osh(tthVar, tthVar.e);
                    this.b = oshVar2;
                    oshVar = oshVar2;
                }
                int i13 = 0;
                for (Object obj6 : oshVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                hhf hhfVar = (hhf) this.b;
                if (hhfVar == null) {
                    gif gifVar = (gif) this;
                    hhf hhfVar2 = new hhf(gifVar, gifVar.e);
                    this.b = hhfVar2;
                    hhfVar = hhfVar2;
                }
                int i14 = 0;
                for (Object obj7 : hhfVar) {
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
                if (((wkf) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((puf) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((uig) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                pkf pkfVar = (pkf) this.c;
                if (pkfVar == null) {
                    wkf wkfVar = (wkf) this;
                    pkf pkfVar2 = new pkf(wkfVar, new tkf(0, wkfVar.h, wkfVar.f));
                    this.c = pkfVar2;
                    return pkfVar2;
                }
                return pkfVar;
            case 1:
                eqf eqfVar = (eqf) this.c;
                if (eqfVar == null) {
                    kqf kqfVar = (kqf) this;
                    eqf eqfVar2 = new eqf(kqfVar, new hqf(0, kqfVar.e));
                    this.c = eqfVar2;
                    return eqfVar2;
                }
                return eqfVar;
            case 2:
                urf urfVar = (urf) this.c;
                if (urfVar == null) {
                    esf esfVar = (esf) this;
                    urf urfVar2 = new urf(esfVar, new yrf(0, esfVar.e));
                    this.c = urfVar2;
                    return urfVar2;
                }
                return urfVar;
            case 3:
                fuf fufVar = (fuf) this.c;
                if (fufVar == null) {
                    puf pufVar = (puf) this;
                    fuf fufVar2 = new fuf(pufVar, new iuf(0, pufVar.h, pufVar.f));
                    this.c = fufVar2;
                    return fufVar2;
                }
                return fufVar;
            case 4:
                iig iigVar = (iig) this.c;
                if (iigVar == null) {
                    uig uigVar = (uig) this;
                    iig iigVar2 = new iig(uigVar, new oig(0, uigVar.h, uigVar.f));
                    this.c = iigVar2;
                    return iigVar2;
                }
                return iigVar;
            case 5:
                dth dthVar = (dth) this.c;
                if (dthVar == null) {
                    tth tthVar = (tth) this;
                    dth dthVar2 = new dth(tthVar, new mth(0, tthVar.e));
                    this.c = dthVar2;
                    return dthVar2;
                }
                return dthVar;
            default:
                vhf vhfVar = (vhf) this.c;
                if (vhfVar == null) {
                    gif gifVar = (gif) this;
                    vhf vhfVar2 = new vhf(gifVar, new xhf(0, gifVar.e));
                    this.c = vhfVar2;
                    return vhfVar2;
                }
                return vhfVar;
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
                int i = ((wkf) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((nkf) entrySet()).iterator();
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
                po6.j(ayb.i(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((aqf) entrySet()).iterator();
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
                Iterator it3 = ((prf) entrySet()).iterator();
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
                int i2 = ((puf) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((ztf) entrySet()).iterator();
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
                po6.j(ayb.i(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((uig) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((qhg) entrySet()).iterator();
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
                po6.j(ayb.i(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((osh) entrySet()).iterator();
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
                Iterator it7 = ((hhf) entrySet()).iterator();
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
                tkf tkfVar = (tkf) this.d;
                if (tkfVar == null) {
                    wkf wkfVar = (wkf) this;
                    tkf tkfVar2 = new tkf(1, wkfVar.h, wkfVar.f);
                    this.d = tkfVar2;
                    return tkfVar2;
                }
                return tkfVar;
            case 1:
                hqf hqfVar = (hqf) this.d;
                if (hqfVar == null) {
                    hqf hqfVar2 = new hqf(1, ((kqf) this).e);
                    this.d = hqfVar2;
                    return hqfVar2;
                }
                return hqfVar;
            case 2:
                yrf yrfVar = (yrf) this.d;
                if (yrfVar == null) {
                    yrf yrfVar2 = new yrf(1, ((esf) this).e);
                    this.d = yrfVar2;
                    return yrfVar2;
                }
                return yrfVar;
            case 3:
                iuf iufVar = (iuf) this.d;
                if (iufVar == null) {
                    puf pufVar = (puf) this;
                    iuf iufVar2 = new iuf(1, pufVar.h, pufVar.f);
                    this.d = iufVar2;
                    return iufVar2;
                }
                return iufVar;
            case 4:
                oig oigVar = (oig) this.d;
                if (oigVar == null) {
                    uig uigVar = (uig) this;
                    oig oigVar2 = new oig(1, uigVar.h, uigVar.f);
                    this.d = oigVar2;
                    return oigVar2;
                }
                return oigVar;
            case 5:
                mth mthVar = (mth) this.d;
                if (mthVar == null) {
                    mth mthVar2 = new mth(1, ((tth) this).e);
                    this.d = mthVar2;
                    return mthVar2;
                }
                return mthVar;
            default:
                xhf xhfVar = (xhf) this.d;
                if (xhfVar == null) {
                    xhf xhfVar2 = new xhf(1, ((gif) this).e);
                    this.d = xhfVar2;
                    return xhfVar2;
                }
                return xhfVar;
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
