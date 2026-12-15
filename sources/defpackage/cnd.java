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
public abstract class cnd implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public cnd(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cnd.b(java.util.Set):void");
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
                pod podVar = (pod) this.d;
                if (podVar == null) {
                    sod sodVar = (sod) this;
                    pod podVar2 = new pod(1, sodVar.h, sodVar.f);
                    this.d = podVar2;
                    podVar = podVar2;
                }
                return podVar.contains(obj);
            case 1:
                fud fudVar = (fud) this.d;
                if (fudVar == null) {
                    fud fudVar2 = new fud(1, ((iud) this).e);
                    this.d = fudVar2;
                    fudVar = fudVar2;
                }
                return fudVar.contains(obj);
            case 2:
                vvd vvdVar = (vvd) this.d;
                if (vvdVar == null) {
                    vvd vvdVar2 = new vvd(1, ((bwd) this).e);
                    this.d = vvdVar2;
                    vvdVar = vvdVar2;
                }
                return vvdVar.contains(obj);
            case 3:
                gyd gydVar = (gyd) this.d;
                if (gydVar == null) {
                    myd mydVar = (myd) this;
                    gyd gydVar2 = new gyd(1, mydVar.h, mydVar.f);
                    this.d = gydVar2;
                    gydVar = gydVar2;
                }
                return gydVar.contains(obj);
            case 4:
                ome omeVar = (ome) this.d;
                if (omeVar == null) {
                    ume umeVar = (ume) this;
                    ome omeVar2 = new ome(1, umeVar.h, umeVar.f);
                    this.d = omeVar2;
                    omeVar = omeVar2;
                }
                return omeVar.contains(obj);
            case 5:
                nxf nxfVar = (nxf) this.d;
                if (nxfVar == null) {
                    nxf nxfVar2 = new nxf(1, ((uxf) this).e);
                    this.d = nxfVar2;
                    nxfVar = nxfVar2;
                }
                return nxfVar.contains(obj);
            default:
                pld pldVar = (pld) this.d;
                if (pldVar == null) {
                    pld pldVar2 = new pld(1, ((zld) this).e);
                    this.d = pldVar2;
                    pldVar = pldVar2;
                }
                return pldVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                iod iodVar = (iod) this.b;
                if (iodVar == null) {
                    sod sodVar = (sod) this;
                    iod iodVar2 = new iod(sodVar, sodVar.f, sodVar.h);
                    this.b = iodVar2;
                    return iodVar2;
                }
                return iodVar;
            case 1:
                ytd ytdVar = (ytd) this.b;
                if (ytdVar == null) {
                    iud iudVar = (iud) this;
                    ytd ytdVar2 = new ytd(iudVar, iudVar.e);
                    this.b = ytdVar2;
                    return ytdVar2;
                }
                return ytdVar;
            case 2:
                mvd mvdVar = (mvd) this.b;
                if (mvdVar == null) {
                    bwd bwdVar = (bwd) this;
                    mvd mvdVar2 = new mvd(bwdVar, bwdVar.e);
                    this.b = mvdVar2;
                    return mvdVar2;
                }
                return mvdVar;
            case 3:
                wxd wxdVar = (wxd) this.b;
                if (wxdVar == null) {
                    myd mydVar = (myd) this;
                    wxd wxdVar2 = new wxd(mydVar, mydVar.f, mydVar.h);
                    this.b = wxdVar2;
                    return wxdVar2;
                }
                return wxdVar;
            case 4:
                ple pleVar = (ple) this.b;
                if (pleVar == null) {
                    ume umeVar = (ume) this;
                    ple pleVar2 = new ple(umeVar, umeVar.f, umeVar.h);
                    this.b = pleVar2;
                    return pleVar2;
                }
                return pleVar;
            case 5:
                pwf pwfVar = (pwf) this.b;
                if (pwfVar == null) {
                    uxf uxfVar = (uxf) this;
                    pwf pwfVar2 = new pwf(uxfVar, uxfVar.e);
                    this.b = pwfVar2;
                    return pwfVar2;
                }
                return pwfVar;
            default:
                zkd zkdVar = (zkd) this.b;
                if (zkdVar == null) {
                    zld zldVar = (zld) this;
                    zkd zkdVar2 = new zkd(zldVar, zldVar.e);
                    this.b = zkdVar2;
                    return zkdVar2;
                }
                return zkdVar;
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
                iod iodVar = (iod) this.b;
                if (iodVar == null) {
                    sod sodVar = (sod) this;
                    iod iodVar2 = new iod(sodVar, sodVar.f, sodVar.h);
                    this.b = iodVar2;
                    iodVar = iodVar2;
                }
                int i8 = 0;
                for (Object obj : iodVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                ytd ytdVar = (ytd) this.b;
                if (ytdVar == null) {
                    iud iudVar = (iud) this;
                    ytd ytdVar2 = new ytd(iudVar, iudVar.e);
                    this.b = ytdVar2;
                    ytdVar = ytdVar2;
                }
                int i9 = 0;
                for (Object obj2 : ytdVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                mvd mvdVar = (mvd) this.b;
                if (mvdVar == null) {
                    bwd bwdVar = (bwd) this;
                    mvd mvdVar2 = new mvd(bwdVar, bwdVar.e);
                    this.b = mvdVar2;
                    mvdVar = mvdVar2;
                }
                int i10 = 0;
                for (Object obj3 : mvdVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                wxd wxdVar = (wxd) this.b;
                if (wxdVar == null) {
                    myd mydVar = (myd) this;
                    wxd wxdVar2 = new wxd(mydVar, mydVar.f, mydVar.h);
                    this.b = wxdVar2;
                    wxdVar = wxdVar2;
                }
                int i11 = 0;
                for (Object obj4 : wxdVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                ple pleVar = (ple) this.b;
                if (pleVar == null) {
                    ume umeVar = (ume) this;
                    ple pleVar2 = new ple(umeVar, umeVar.f, umeVar.h);
                    this.b = pleVar2;
                    pleVar = pleVar2;
                }
                int i12 = 0;
                for (Object obj5 : pleVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                pwf pwfVar = (pwf) this.b;
                if (pwfVar == null) {
                    uxf uxfVar = (uxf) this;
                    pwf pwfVar2 = new pwf(uxfVar, uxfVar.e);
                    this.b = pwfVar2;
                    pwfVar = pwfVar2;
                }
                int i13 = 0;
                for (Object obj6 : pwfVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                zkd zkdVar = (zkd) this.b;
                if (zkdVar == null) {
                    zld zldVar = (zld) this;
                    zkd zkdVar2 = new zkd(zldVar, zldVar.e);
                    this.b = zkdVar2;
                    zkdVar = zkdVar2;
                }
                int i14 = 0;
                for (Object obj7 : zkdVar) {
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
                if (((sod) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((myd) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((ume) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                kod kodVar = (kod) this.c;
                if (kodVar == null) {
                    sod sodVar = (sod) this;
                    kod kodVar2 = new kod(sodVar, new pod(0, sodVar.h, sodVar.f));
                    this.c = kodVar2;
                    return kodVar2;
                }
                return kodVar;
            case 1:
                cud cudVar = (cud) this.c;
                if (cudVar == null) {
                    iud iudVar = (iud) this;
                    cud cudVar2 = new cud(iudVar, new fud(0, iudVar.e));
                    this.c = cudVar2;
                    return cudVar2;
                }
                return cudVar;
            case 2:
                rvd rvdVar = (rvd) this.c;
                if (rvdVar == null) {
                    bwd bwdVar = (bwd) this;
                    rvd rvdVar2 = new rvd(bwdVar, new vvd(0, bwdVar.e));
                    this.c = rvdVar2;
                    return rvdVar2;
                }
                return rvdVar;
            case 3:
                cyd cydVar = (cyd) this.c;
                if (cydVar == null) {
                    myd mydVar = (myd) this;
                    cyd cydVar2 = new cyd(mydVar, new gyd(0, mydVar.h, mydVar.f));
                    this.c = cydVar2;
                    return cydVar2;
                }
                return cydVar;
            case 4:
                ime imeVar = (ime) this.c;
                if (imeVar == null) {
                    ume umeVar = (ume) this;
                    ime imeVar2 = new ime(umeVar, new ome(0, umeVar.h, umeVar.f));
                    this.c = imeVar2;
                    return imeVar2;
                }
                return imeVar;
            case 5:
                exf exfVar = (exf) this.c;
                if (exfVar == null) {
                    uxf uxfVar = (uxf) this;
                    exf exfVar2 = new exf(uxfVar, new nxf(0, uxfVar.e));
                    this.c = exfVar2;
                    return exfVar2;
                }
                return exfVar;
            default:
                nld nldVar = (nld) this.c;
                if (nldVar == null) {
                    zld zldVar = (zld) this;
                    nld nldVar2 = new nld(zldVar, new pld(0, zldVar.e));
                    this.c = nldVar2;
                    return nldVar2;
                }
                return nldVar;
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
                int i = ((sod) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((iod) entrySet()).iterator();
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
                ji6.j(ss9.j(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((ytd) entrySet()).iterator();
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
                Iterator it3 = ((mvd) entrySet()).iterator();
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
                int i2 = ((myd) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((wxd) entrySet()).iterator();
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
                ji6.j(ss9.j(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((ume) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((ple) entrySet()).iterator();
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
                ji6.j(ss9.j(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((pwf) entrySet()).iterator();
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
                Iterator it7 = ((zkd) entrySet()).iterator();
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
                pod podVar = (pod) this.d;
                if (podVar == null) {
                    sod sodVar = (sod) this;
                    pod podVar2 = new pod(1, sodVar.h, sodVar.f);
                    this.d = podVar2;
                    return podVar2;
                }
                return podVar;
            case 1:
                fud fudVar = (fud) this.d;
                if (fudVar == null) {
                    fud fudVar2 = new fud(1, ((iud) this).e);
                    this.d = fudVar2;
                    return fudVar2;
                }
                return fudVar;
            case 2:
                vvd vvdVar = (vvd) this.d;
                if (vvdVar == null) {
                    vvd vvdVar2 = new vvd(1, ((bwd) this).e);
                    this.d = vvdVar2;
                    return vvdVar2;
                }
                return vvdVar;
            case 3:
                gyd gydVar = (gyd) this.d;
                if (gydVar == null) {
                    myd mydVar = (myd) this;
                    gyd gydVar2 = new gyd(1, mydVar.h, mydVar.f);
                    this.d = gydVar2;
                    return gydVar2;
                }
                return gydVar;
            case 4:
                ome omeVar = (ome) this.d;
                if (omeVar == null) {
                    ume umeVar = (ume) this;
                    ome omeVar2 = new ome(1, umeVar.h, umeVar.f);
                    this.d = omeVar2;
                    return omeVar2;
                }
                return omeVar;
            case 5:
                nxf nxfVar = (nxf) this.d;
                if (nxfVar == null) {
                    nxf nxfVar2 = new nxf(1, ((uxf) this).e);
                    this.d = nxfVar2;
                    return nxfVar2;
                }
                return nxfVar;
            default:
                pld pldVar = (pld) this.d;
                if (pldVar == null) {
                    pld pldVar2 = new pld(1, ((zld) this).e);
                    this.d = pldVar2;
                    return pldVar2;
                }
                return pldVar;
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
