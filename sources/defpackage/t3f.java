package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class t3f {
    public static final t3f c = new t3f();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final wj6 a = new wj6((byte) 1);

    public final l4f a(Class cls) {
        boolean z;
        l4f l;
        Class cls2;
        Charset charset = uve.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            l4f l4fVar = (l4f) concurrentHashMap.get(cls);
            if (l4fVar == null) {
                Class cls3 = t4f.a;
                if (!bve.class.isAssignableFrom(cls) && (cls2 = t4f.a) != null && !cls2.isAssignableFrom(cls)) {
                    kr5.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                g4f zzb = ((j0f) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (bve.class.isAssignableFrom(cls)) {
                        l = new m2f(t4f.d, tse.a, zzb.a);
                    } else {
                        a7f a7fVar = t4f.b;
                        kse kseVar = tse.b;
                        if (kseVar != null) {
                            l = new m2f(a7fVar, kseVar, zzb.a);
                        } else {
                            wtb.i("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (bve.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = f2f.l(zzb, d3f.b, nye.b, t4f.d, tse.a, i1f.b);
                    } else {
                        l = f2f.l(zzb, d3f.b, nye.b, t4f.d, null, i1f.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    h3f h3fVar = d3f.a;
                    xye xyeVar = nye.a;
                    a7f a7fVar2 = t4f.b;
                    kse kseVar2 = tse.b;
                    if (kseVar2 != null) {
                        l = f2f.l(zzb, h3fVar, xyeVar, a7fVar2, kseVar2, i1f.a);
                    } else {
                        wtb.i("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = f2f.l(zzb, d3f.a, nye.a, t4f.c, null, i1f.a);
                }
                l4f l4fVar2 = (l4f) concurrentHashMap.putIfAbsent(cls, l);
                if (l4fVar2 != null) {
                    return l4fVar2;
                }
                return l;
            }
            return l4fVar;
        }
        m6d.h("messageType");
        return null;
    }
}
