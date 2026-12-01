package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class k6f {
    public static final k6f c = new k6f();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final xl6 a = new xl6((byte) 1);

    public final c7f a(Class cls) {
        boolean z;
        c7f l;
        Class cls2;
        Charset charset = mye.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            c7f c7fVar = (c7f) concurrentHashMap.get(cls);
            if (c7fVar == null) {
                Class cls3 = k7f.a;
                if (!txe.class.isAssignableFrom(cls) && (cls2 = k7f.a) != null && !cls2.isAssignableFrom(cls)) {
                    te6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                x6f zzb = ((b3f) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (txe.class.isAssignableFrom(cls)) {
                        l = new d5f(k7f.d, lve.a, zzb.a);
                    } else {
                        r9f r9fVar = k7f.b;
                        cve cveVar = lve.b;
                        if (cveVar != null) {
                            l = new d5f(r9fVar, cveVar, zzb.a);
                        } else {
                            nmb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (txe.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = w4f.l(zzb, u5f.b, f1f.b, k7f.d, lve.a, a4f.b);
                    } else {
                        l = w4f.l(zzb, u5f.b, f1f.b, k7f.d, null, a4f.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    y5f y5fVar = u5f.a;
                    p1f p1fVar = f1f.a;
                    r9f r9fVar2 = k7f.b;
                    cve cveVar2 = lve.b;
                    if (cveVar2 != null) {
                        l = w4f.l(zzb, y5fVar, p1fVar, r9fVar2, cveVar2, a4f.a);
                    } else {
                        nmb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = w4f.l(zzb, u5f.a, f1f.a, k7f.c, null, a4f.a);
                }
                c7f c7fVar2 = (c7f) concurrentHashMap.putIfAbsent(cls, l);
                if (c7fVar2 != null) {
                    return c7fVar2;
                }
                return l;
            }
            return c7fVar;
        }
        p5d.j("messageType");
        return null;
    }
}
