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
public abstract class dld implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public dld(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dld.b(java.util.Set):void");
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
                qmd qmdVar = (qmd) this.d;
                if (qmdVar == null) {
                    tmd tmdVar = (tmd) this;
                    qmd qmdVar2 = new qmd(1, tmdVar.h, tmdVar.f);
                    this.d = qmdVar2;
                    qmdVar = qmdVar2;
                }
                return qmdVar.contains(obj);
            case 1:
                gsd gsdVar = (gsd) this.d;
                if (gsdVar == null) {
                    gsd gsdVar2 = new gsd(1, ((jsd) this).e);
                    this.d = gsdVar2;
                    gsdVar = gsdVar2;
                }
                return gsdVar.contains(obj);
            case 2:
                wtd wtdVar = (wtd) this.d;
                if (wtdVar == null) {
                    wtd wtdVar2 = new wtd(1, ((cud) this).e);
                    this.d = wtdVar2;
                    wtdVar = wtdVar2;
                }
                return wtdVar.contains(obj);
            case 3:
                hwd hwdVar = (hwd) this.d;
                if (hwdVar == null) {
                    nwd nwdVar = (nwd) this;
                    hwd hwdVar2 = new hwd(1, nwdVar.h, nwdVar.f);
                    this.d = hwdVar2;
                    hwdVar = hwdVar2;
                }
                return hwdVar.contains(obj);
            case 4:
                pke pkeVar = (pke) this.d;
                if (pkeVar == null) {
                    vke vkeVar = (vke) this;
                    pke pkeVar2 = new pke(1, vkeVar.h, vkeVar.f);
                    this.d = pkeVar2;
                    pkeVar = pkeVar2;
                }
                return pkeVar.contains(obj);
            case 5:
                pvf pvfVar = (pvf) this.d;
                if (pvfVar == null) {
                    pvf pvfVar2 = new pvf(1, ((wvf) this).e);
                    this.d = pvfVar2;
                    pvfVar = pvfVar2;
                }
                return pvfVar.contains(obj);
            default:
                qjd qjdVar = (qjd) this.d;
                if (qjdVar == null) {
                    qjd qjdVar2 = new qjd(1, ((akd) this).e);
                    this.d = qjdVar2;
                    qjdVar = qjdVar2;
                }
                return qjdVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                jmd jmdVar = (jmd) this.b;
                if (jmdVar == null) {
                    tmd tmdVar = (tmd) this;
                    jmd jmdVar2 = new jmd(tmdVar, tmdVar.f, tmdVar.h);
                    this.b = jmdVar2;
                    return jmdVar2;
                }
                return jmdVar;
            case 1:
                zrd zrdVar = (zrd) this.b;
                if (zrdVar == null) {
                    jsd jsdVar = (jsd) this;
                    zrd zrdVar2 = new zrd(jsdVar, jsdVar.e);
                    this.b = zrdVar2;
                    return zrdVar2;
                }
                return zrdVar;
            case 2:
                ntd ntdVar = (ntd) this.b;
                if (ntdVar == null) {
                    cud cudVar = (cud) this;
                    ntd ntdVar2 = new ntd(cudVar, cudVar.e);
                    this.b = ntdVar2;
                    return ntdVar2;
                }
                return ntdVar;
            case 3:
                xvd xvdVar = (xvd) this.b;
                if (xvdVar == null) {
                    nwd nwdVar = (nwd) this;
                    xvd xvdVar2 = new xvd(nwdVar, nwdVar.f, nwdVar.h);
                    this.b = xvdVar2;
                    return xvdVar2;
                }
                return xvdVar;
            case 4:
                qje qjeVar = (qje) this.b;
                if (qjeVar == null) {
                    vke vkeVar = (vke) this;
                    qje qjeVar2 = new qje(vkeVar, vkeVar.f, vkeVar.h);
                    this.b = qjeVar2;
                    return qjeVar2;
                }
                return qjeVar;
            case 5:
                quf qufVar = (quf) this.b;
                if (qufVar == null) {
                    wvf wvfVar = (wvf) this;
                    quf qufVar2 = new quf(wvfVar, wvfVar.e);
                    this.b = qufVar2;
                    return qufVar2;
                }
                return qufVar;
            default:
                ajd ajdVar = (ajd) this.b;
                if (ajdVar == null) {
                    akd akdVar = (akd) this;
                    ajd ajdVar2 = new ajd(akdVar, akdVar.e);
                    this.b = ajdVar2;
                    return ajdVar2;
                }
                return ajdVar;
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
                jmd jmdVar = (jmd) this.b;
                if (jmdVar == null) {
                    tmd tmdVar = (tmd) this;
                    jmd jmdVar2 = new jmd(tmdVar, tmdVar.f, tmdVar.h);
                    this.b = jmdVar2;
                    jmdVar = jmdVar2;
                }
                int i8 = 0;
                for (Object obj : jmdVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                zrd zrdVar = (zrd) this.b;
                if (zrdVar == null) {
                    jsd jsdVar = (jsd) this;
                    zrd zrdVar2 = new zrd(jsdVar, jsdVar.e);
                    this.b = zrdVar2;
                    zrdVar = zrdVar2;
                }
                int i9 = 0;
                for (Object obj2 : zrdVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                ntd ntdVar = (ntd) this.b;
                if (ntdVar == null) {
                    cud cudVar = (cud) this;
                    ntd ntdVar2 = new ntd(cudVar, cudVar.e);
                    this.b = ntdVar2;
                    ntdVar = ntdVar2;
                }
                int i10 = 0;
                for (Object obj3 : ntdVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                xvd xvdVar = (xvd) this.b;
                if (xvdVar == null) {
                    nwd nwdVar = (nwd) this;
                    xvd xvdVar2 = new xvd(nwdVar, nwdVar.f, nwdVar.h);
                    this.b = xvdVar2;
                    xvdVar = xvdVar2;
                }
                int i11 = 0;
                for (Object obj4 : xvdVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                qje qjeVar = (qje) this.b;
                if (qjeVar == null) {
                    vke vkeVar = (vke) this;
                    qje qjeVar2 = new qje(vkeVar, vkeVar.f, vkeVar.h);
                    this.b = qjeVar2;
                    qjeVar = qjeVar2;
                }
                int i12 = 0;
                for (Object obj5 : qjeVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                quf qufVar = (quf) this.b;
                if (qufVar == null) {
                    wvf wvfVar = (wvf) this;
                    quf qufVar2 = new quf(wvfVar, wvfVar.e);
                    this.b = qufVar2;
                    qufVar = qufVar2;
                }
                int i13 = 0;
                for (Object obj6 : qufVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                ajd ajdVar = (ajd) this.b;
                if (ajdVar == null) {
                    akd akdVar = (akd) this;
                    ajd ajdVar2 = new ajd(akdVar, akdVar.e);
                    this.b = ajdVar2;
                    ajdVar = ajdVar2;
                }
                int i14 = 0;
                for (Object obj7 : ajdVar) {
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
                if (((tmd) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((nwd) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((vke) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                lmd lmdVar = (lmd) this.c;
                if (lmdVar == null) {
                    tmd tmdVar = (tmd) this;
                    lmd lmdVar2 = new lmd(tmdVar, new qmd(0, tmdVar.h, tmdVar.f));
                    this.c = lmdVar2;
                    return lmdVar2;
                }
                return lmdVar;
            case 1:
                dsd dsdVar = (dsd) this.c;
                if (dsdVar == null) {
                    jsd jsdVar = (jsd) this;
                    dsd dsdVar2 = new dsd(jsdVar, new gsd(0, jsdVar.e));
                    this.c = dsdVar2;
                    return dsdVar2;
                }
                return dsdVar;
            case 2:
                std stdVar = (std) this.c;
                if (stdVar == null) {
                    cud cudVar = (cud) this;
                    std stdVar2 = new std(cudVar, new wtd(0, cudVar.e));
                    this.c = stdVar2;
                    return stdVar2;
                }
                return stdVar;
            case 3:
                ewd ewdVar = (ewd) this.c;
                if (ewdVar == null) {
                    nwd nwdVar = (nwd) this;
                    ewd ewdVar2 = new ewd(nwdVar, new hwd(0, nwdVar.h, nwdVar.f));
                    this.c = ewdVar2;
                    return ewdVar2;
                }
                return ewdVar;
            case 4:
                jke jkeVar = (jke) this.c;
                if (jkeVar == null) {
                    vke vkeVar = (vke) this;
                    jke jkeVar2 = new jke(vkeVar, new pke(0, vkeVar.h, vkeVar.f));
                    this.c = jkeVar2;
                    return jkeVar2;
                }
                return jkeVar;
            case 5:
                gvf gvfVar = (gvf) this.c;
                if (gvfVar == null) {
                    wvf wvfVar = (wvf) this;
                    gvf gvfVar2 = new gvf(wvfVar, new pvf(0, wvfVar.e));
                    this.c = gvfVar2;
                    return gvfVar2;
                }
                return gvfVar;
            default:
                ojd ojdVar = (ojd) this.c;
                if (ojdVar == null) {
                    akd akdVar = (akd) this;
                    ojd ojdVar2 = new ojd(akdVar, new qjd(0, akdVar.e));
                    this.c = ojdVar2;
                    return ojdVar2;
                }
                return ojdVar;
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
                int i = ((tmd) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((jmd) entrySet()).iterator();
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
                jh6.j(op9.k(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((zrd) entrySet()).iterator();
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
                Iterator it3 = ((ntd) entrySet()).iterator();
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
                int i2 = ((nwd) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((xvd) entrySet()).iterator();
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
                jh6.j(op9.k(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((vke) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((qje) entrySet()).iterator();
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
                jh6.j(op9.k(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((quf) entrySet()).iterator();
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
                Iterator it7 = ((ajd) entrySet()).iterator();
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
                qmd qmdVar = (qmd) this.d;
                if (qmdVar == null) {
                    tmd tmdVar = (tmd) this;
                    qmd qmdVar2 = new qmd(1, tmdVar.h, tmdVar.f);
                    this.d = qmdVar2;
                    return qmdVar2;
                }
                return qmdVar;
            case 1:
                gsd gsdVar = (gsd) this.d;
                if (gsdVar == null) {
                    gsd gsdVar2 = new gsd(1, ((jsd) this).e);
                    this.d = gsdVar2;
                    return gsdVar2;
                }
                return gsdVar;
            case 2:
                wtd wtdVar = (wtd) this.d;
                if (wtdVar == null) {
                    wtd wtdVar2 = new wtd(1, ((cud) this).e);
                    this.d = wtdVar2;
                    return wtdVar2;
                }
                return wtdVar;
            case 3:
                hwd hwdVar = (hwd) this.d;
                if (hwdVar == null) {
                    nwd nwdVar = (nwd) this;
                    hwd hwdVar2 = new hwd(1, nwdVar.h, nwdVar.f);
                    this.d = hwdVar2;
                    return hwdVar2;
                }
                return hwdVar;
            case 4:
                pke pkeVar = (pke) this.d;
                if (pkeVar == null) {
                    vke vkeVar = (vke) this;
                    pke pkeVar2 = new pke(1, vkeVar.h, vkeVar.f);
                    this.d = pkeVar2;
                    return pkeVar2;
                }
                return pkeVar;
            case 5:
                pvf pvfVar = (pvf) this.d;
                if (pvfVar == null) {
                    pvf pvfVar2 = new pvf(1, ((wvf) this).e);
                    this.d = pvfVar2;
                    return pvfVar2;
                }
                return pvfVar;
            default:
                qjd qjdVar = (qjd) this.d;
                if (qjdVar == null) {
                    qjd qjdVar2 = new qjd(1, ((akd) this).e);
                    this.d = qjdVar2;
                    return qjdVar2;
                }
                return qjdVar;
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
