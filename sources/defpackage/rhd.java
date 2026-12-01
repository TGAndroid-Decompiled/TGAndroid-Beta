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
public abstract class rhd implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public rhd(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rhd.b(java.util.Set):void");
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
                ejd ejdVar = (ejd) this.d;
                if (ejdVar == null) {
                    hjd hjdVar = (hjd) this;
                    ejd ejdVar2 = new ejd(1, hjdVar.h, hjdVar.f);
                    this.d = ejdVar2;
                    ejdVar = ejdVar2;
                }
                return ejdVar.contains(obj);
            case 1:
                uod uodVar = (uod) this.d;
                if (uodVar == null) {
                    uod uodVar2 = new uod(1, ((xod) this).e);
                    this.d = uodVar2;
                    uodVar = uodVar2;
                }
                return uodVar.contains(obj);
            case 2:
                kqd kqdVar = (kqd) this.d;
                if (kqdVar == null) {
                    kqd kqdVar2 = new kqd(1, ((qqd) this).e);
                    this.d = kqdVar2;
                    kqdVar = kqdVar2;
                }
                return kqdVar.contains(obj);
            case 3:
                vsd vsdVar = (vsd) this.d;
                if (vsdVar == null) {
                    btd btdVar = (btd) this;
                    vsd vsdVar2 = new vsd(1, btdVar.h, btdVar.f);
                    this.d = vsdVar2;
                    vsdVar = vsdVar2;
                }
                return vsdVar.contains(obj);
            case 4:
                dhe dheVar = (dhe) this.d;
                if (dheVar == null) {
                    jhe jheVar = (jhe) this;
                    dhe dheVar2 = new dhe(1, jheVar.h, jheVar.f);
                    this.d = dheVar2;
                    dheVar = dheVar2;
                }
                return dheVar.contains(obj);
            case 5:
                bsf bsfVar = (bsf) this.d;
                if (bsfVar == null) {
                    bsf bsfVar2 = new bsf(1, ((isf) this).e);
                    this.d = bsfVar2;
                    bsfVar = bsfVar2;
                }
                return bsfVar.contains(obj);
            default:
                egd egdVar = (egd) this.d;
                if (egdVar == null) {
                    egd egdVar2 = new egd(1, ((ogd) this).e);
                    this.d = egdVar2;
                    egdVar = egdVar2;
                }
                return egdVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                xid xidVar = (xid) this.b;
                if (xidVar == null) {
                    hjd hjdVar = (hjd) this;
                    xid xidVar2 = new xid(hjdVar, hjdVar.f, hjdVar.h);
                    this.b = xidVar2;
                    return xidVar2;
                }
                return xidVar;
            case 1:
                nod nodVar = (nod) this.b;
                if (nodVar == null) {
                    xod xodVar = (xod) this;
                    nod nodVar2 = new nod(xodVar, xodVar.e);
                    this.b = nodVar2;
                    return nodVar2;
                }
                return nodVar;
            case 2:
                bqd bqdVar = (bqd) this.b;
                if (bqdVar == null) {
                    qqd qqdVar = (qqd) this;
                    bqd bqdVar2 = new bqd(qqdVar, qqdVar.e);
                    this.b = bqdVar2;
                    return bqdVar2;
                }
                return bqdVar;
            case 3:
                lsd lsdVar = (lsd) this.b;
                if (lsdVar == null) {
                    btd btdVar = (btd) this;
                    lsd lsdVar2 = new lsd(btdVar, btdVar.f, btdVar.h);
                    this.b = lsdVar2;
                    return lsdVar2;
                }
                return lsdVar;
            case 4:
                ege egeVar = (ege) this.b;
                if (egeVar == null) {
                    jhe jheVar = (jhe) this;
                    ege egeVar2 = new ege(jheVar, jheVar.f, jheVar.h);
                    this.b = egeVar2;
                    return egeVar2;
                }
                return egeVar;
            case 5:
                drf drfVar = (drf) this.b;
                if (drfVar == null) {
                    isf isfVar = (isf) this;
                    drf drfVar2 = new drf(isfVar, isfVar.e);
                    this.b = drfVar2;
                    return drfVar2;
                }
                return drfVar;
            default:
                ofd ofdVar = (ofd) this.b;
                if (ofdVar == null) {
                    ogd ogdVar = (ogd) this;
                    ofd ofdVar2 = new ofd(ogdVar, ogdVar.e);
                    this.b = ofdVar2;
                    return ofdVar2;
                }
                return ofdVar;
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
                xid xidVar = (xid) this.b;
                if (xidVar == null) {
                    hjd hjdVar = (hjd) this;
                    xid xidVar2 = new xid(hjdVar, hjdVar.f, hjdVar.h);
                    this.b = xidVar2;
                    xidVar = xidVar2;
                }
                int i8 = 0;
                for (Object obj : xidVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                nod nodVar = (nod) this.b;
                if (nodVar == null) {
                    xod xodVar = (xod) this;
                    nod nodVar2 = new nod(xodVar, xodVar.e);
                    this.b = nodVar2;
                    nodVar = nodVar2;
                }
                int i9 = 0;
                for (Object obj2 : nodVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                bqd bqdVar = (bqd) this.b;
                if (bqdVar == null) {
                    qqd qqdVar = (qqd) this;
                    bqd bqdVar2 = new bqd(qqdVar, qqdVar.e);
                    this.b = bqdVar2;
                    bqdVar = bqdVar2;
                }
                int i10 = 0;
                for (Object obj3 : bqdVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                lsd lsdVar = (lsd) this.b;
                if (lsdVar == null) {
                    btd btdVar = (btd) this;
                    lsd lsdVar2 = new lsd(btdVar, btdVar.f, btdVar.h);
                    this.b = lsdVar2;
                    lsdVar = lsdVar2;
                }
                int i11 = 0;
                for (Object obj4 : lsdVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                ege egeVar = (ege) this.b;
                if (egeVar == null) {
                    jhe jheVar = (jhe) this;
                    ege egeVar2 = new ege(jheVar, jheVar.f, jheVar.h);
                    this.b = egeVar2;
                    egeVar = egeVar2;
                }
                int i12 = 0;
                for (Object obj5 : egeVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                drf drfVar = (drf) this.b;
                if (drfVar == null) {
                    isf isfVar = (isf) this;
                    drf drfVar2 = new drf(isfVar, isfVar.e);
                    this.b = drfVar2;
                    drfVar = drfVar2;
                }
                int i13 = 0;
                for (Object obj6 : drfVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                ofd ofdVar = (ofd) this.b;
                if (ofdVar == null) {
                    ogd ogdVar = (ogd) this;
                    ofd ofdVar2 = new ofd(ogdVar, ogdVar.e);
                    this.b = ofdVar2;
                    ofdVar = ofdVar2;
                }
                int i14 = 0;
                for (Object obj7 : ofdVar) {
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
                if (((hjd) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((btd) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((jhe) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                zid zidVar = (zid) this.c;
                if (zidVar == null) {
                    hjd hjdVar = (hjd) this;
                    zid zidVar2 = new zid(hjdVar, new ejd(0, hjdVar.h, hjdVar.f));
                    this.c = zidVar2;
                    return zidVar2;
                }
                return zidVar;
            case 1:
                rod rodVar = (rod) this.c;
                if (rodVar == null) {
                    xod xodVar = (xod) this;
                    rod rodVar2 = new rod(xodVar, new uod(0, xodVar.e));
                    this.c = rodVar2;
                    return rodVar2;
                }
                return rodVar;
            case 2:
                gqd gqdVar = (gqd) this.c;
                if (gqdVar == null) {
                    qqd qqdVar = (qqd) this;
                    gqd gqdVar2 = new gqd(qqdVar, new kqd(0, qqdVar.e));
                    this.c = gqdVar2;
                    return gqdVar2;
                }
                return gqdVar;
            case 3:
                ssd ssdVar = (ssd) this.c;
                if (ssdVar == null) {
                    btd btdVar = (btd) this;
                    ssd ssdVar2 = new ssd(btdVar, new vsd(0, btdVar.h, btdVar.f));
                    this.c = ssdVar2;
                    return ssdVar2;
                }
                return ssdVar;
            case 4:
                xge xgeVar = (xge) this.c;
                if (xgeVar == null) {
                    jhe jheVar = (jhe) this;
                    xge xgeVar2 = new xge(jheVar, new dhe(0, jheVar.h, jheVar.f));
                    this.c = xgeVar2;
                    return xgeVar2;
                }
                return xgeVar;
            case 5:
                srf srfVar = (srf) this.c;
                if (srfVar == null) {
                    isf isfVar = (isf) this;
                    srf srfVar2 = new srf(isfVar, new bsf(0, isfVar.e));
                    this.c = srfVar2;
                    return srfVar2;
                }
                return srfVar;
            default:
                cgd cgdVar = (cgd) this.c;
                if (cgdVar == null) {
                    ogd ogdVar = (ogd) this;
                    cgd cgdVar2 = new cgd(ogdVar, new egd(0, ogdVar.e));
                    this.c = cgdVar2;
                    return cgdVar2;
                }
                return cgdVar;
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
                int i = ((hjd) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((xid) entrySet()).iterator();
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
                te6.i(nm9.j(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((nod) entrySet()).iterator();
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
                Iterator it3 = ((bqd) entrySet()).iterator();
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
                int i2 = ((btd) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((lsd) entrySet()).iterator();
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
                te6.i(nm9.j(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((jhe) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((ege) entrySet()).iterator();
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
                te6.i(nm9.j(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((drf) entrySet()).iterator();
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
                Iterator it7 = ((ofd) entrySet()).iterator();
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
                ejd ejdVar = (ejd) this.d;
                if (ejdVar == null) {
                    hjd hjdVar = (hjd) this;
                    ejd ejdVar2 = new ejd(1, hjdVar.h, hjdVar.f);
                    this.d = ejdVar2;
                    return ejdVar2;
                }
                return ejdVar;
            case 1:
                uod uodVar = (uod) this.d;
                if (uodVar == null) {
                    uod uodVar2 = new uod(1, ((xod) this).e);
                    this.d = uodVar2;
                    return uodVar2;
                }
                return uodVar;
            case 2:
                kqd kqdVar = (kqd) this.d;
                if (kqdVar == null) {
                    kqd kqdVar2 = new kqd(1, ((qqd) this).e);
                    this.d = kqdVar2;
                    return kqdVar2;
                }
                return kqdVar;
            case 3:
                vsd vsdVar = (vsd) this.d;
                if (vsdVar == null) {
                    btd btdVar = (btd) this;
                    vsd vsdVar2 = new vsd(1, btdVar.h, btdVar.f);
                    this.d = vsdVar2;
                    return vsdVar2;
                }
                return vsdVar;
            case 4:
                dhe dheVar = (dhe) this.d;
                if (dheVar == null) {
                    jhe jheVar = (jhe) this;
                    dhe dheVar2 = new dhe(1, jheVar.h, jheVar.f);
                    this.d = dheVar2;
                    return dheVar2;
                }
                return dheVar;
            case 5:
                bsf bsfVar = (bsf) this.d;
                if (bsfVar == null) {
                    bsf bsfVar2 = new bsf(1, ((isf) this).e);
                    this.d = bsfVar2;
                    return bsfVar2;
                }
                return bsfVar;
            default:
                egd egdVar = (egd) this.d;
                if (egdVar == null) {
                    egd egdVar2 = new egd(1, ((ogd) this).e);
                    this.d = egdVar2;
                    return egdVar2;
                }
                return egdVar;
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
