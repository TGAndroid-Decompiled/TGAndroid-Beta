package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class mtf {
    public static final mtf c = new mtf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ghd a = new ghd((byte) 2);

    public final ptf a(Class cls) {
        boolean z;
        ptf j;
        Class cls2;
        Charset charset = asf.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            ptf ptfVar = (ptf) concurrentHashMap.get(cls);
            if (ptfVar == null) {
                Class cls3 = qtf.a;
                if (!rrf.class.isAssignableFrom(cls) && (cls2 = qtf.a) != null && !cls2.isAssignableFrom(cls)) {
                    zf6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                otf zzb = ((wsf) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (rrf.class.isAssignableFrom(cls)) {
                        j = new itf(qtf.c, lrf.a, zzb.a);
                    } else {
                        ztf ztfVar = qtf.b;
                        krf krfVar = lrf.b;
                        if (krfVar != null) {
                            j = new itf(ztfVar, krfVar, zzb.a);
                        } else {
                            xob.c("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (rrf.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = ktf.a;
                        ssf ssfVar = usf.b;
                        ztf ztfVar2 = qtf.c;
                        krf krfVar2 = lrf.a;
                        int i2 = ysf.a;
                        j = htf.j(zzb, ssfVar, ztfVar2, krfVar2);
                    } else {
                        int i3 = ktf.a;
                        ssf ssfVar2 = usf.b;
                        ztf ztfVar3 = qtf.c;
                        int i4 = ysf.a;
                        j = htf.j(zzb, ssfVar2, ztfVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = ktf.a;
                    qsf qsfVar = usf.a;
                    ztf ztfVar4 = qtf.b;
                    krf krfVar3 = lrf.b;
                    if (krfVar3 != null) {
                        int i6 = ysf.a;
                        j = htf.j(zzb, qsfVar, ztfVar4, krfVar3);
                    } else {
                        xob.c("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = ktf.a;
                    qsf qsfVar2 = usf.a;
                    ztf ztfVar5 = qtf.b;
                    int i8 = ysf.a;
                    j = htf.j(zzb, qsfVar2, ztfVar5, null);
                }
                ptf ptfVar2 = (ptf) concurrentHashMap.putIfAbsent(cls, j);
                if (ptfVar2 == null) {
                    return j;
                }
                return ptfVar2;
            }
            return ptfVar;
        }
        b8d.i("messageType");
        return null;
    }
}
