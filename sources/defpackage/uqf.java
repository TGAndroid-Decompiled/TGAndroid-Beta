package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class uqf {
    public static final uqf c = new uqf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final oed a = new oed((byte) 2);

    public final xqf a(Class cls) {
        boolean z;
        xqf j;
        Class cls2;
        Charset charset = ipf.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            xqf xqfVar = (xqf) concurrentHashMap.get(cls);
            if (xqfVar == null) {
                Class cls3 = yqf.a;
                if (!zof.class.isAssignableFrom(cls) && (cls2 = yqf.a) != null && !cls2.isAssignableFrom(cls)) {
                    te6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                wqf zzb = ((eqf) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (zof.class.isAssignableFrom(cls)) {
                        j = new qqf(yqf.c, tof.a, zzb.a);
                    } else {
                        hrf hrfVar = yqf.b;
                        sof sofVar = tof.b;
                        if (sofVar != null) {
                            j = new qqf(hrfVar, sofVar, zzb.a);
                        } else {
                            nmb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (zof.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = sqf.a;
                        aqf aqfVar = cqf.b;
                        hrf hrfVar2 = yqf.c;
                        sof sofVar2 = tof.a;
                        int i2 = gqf.a;
                        j = pqf.j(zzb, aqfVar, hrfVar2, sofVar2);
                    } else {
                        int i3 = sqf.a;
                        aqf aqfVar2 = cqf.b;
                        hrf hrfVar3 = yqf.c;
                        int i4 = gqf.a;
                        j = pqf.j(zzb, aqfVar2, hrfVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = sqf.a;
                    ypf ypfVar = cqf.a;
                    hrf hrfVar4 = yqf.b;
                    sof sofVar3 = tof.b;
                    if (sofVar3 != null) {
                        int i6 = gqf.a;
                        j = pqf.j(zzb, ypfVar, hrfVar4, sofVar3);
                    } else {
                        nmb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = sqf.a;
                    ypf ypfVar2 = cqf.a;
                    hrf hrfVar5 = yqf.b;
                    int i8 = gqf.a;
                    j = pqf.j(zzb, ypfVar2, hrfVar5, null);
                }
                xqf xqfVar2 = (xqf) concurrentHashMap.putIfAbsent(cls, j);
                if (xqfVar2 == null) {
                    return j;
                }
                return xqfVar2;
            }
            return xqfVar;
        }
        p5d.j("messageType");
        return null;
    }
}
