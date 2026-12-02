package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class n7f {
    public static final n7f c = new n7f();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final if9 a = new if9((byte) 2);

    public final f8f a(Class cls) {
        boolean z;
        f8f l;
        Class cls2;
        Charset charset = oze.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            f8f f8fVar = (f8f) concurrentHashMap.get(cls);
            if (f8fVar == null) {
                Class cls3 = o8f.a;
                if (!vye.class.isAssignableFrom(cls) && (cls2 = o8f.a) != null && !cls2.isAssignableFrom(cls)) {
                    of6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                a8f zzb = ((d4f) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (vye.class.isAssignableFrom(cls)) {
                        l = new g6f(o8f.d, nwe.a, zzb.a);
                    } else {
                        vaf vafVar = o8f.b;
                        ewe eweVar = nwe.b;
                        if (eweVar != null) {
                            l = new g6f(vafVar, eweVar, zzb.a);
                        } else {
                            knb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (vye.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = z5f.l(zzb, x6f.b, h2f.b, o8f.d, nwe.a, c5f.b);
                    } else {
                        l = z5f.l(zzb, x6f.b, h2f.b, o8f.d, null, c5f.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    b7f b7fVar = x6f.a;
                    r2f r2fVar = h2f.a;
                    vaf vafVar2 = o8f.b;
                    ewe eweVar2 = nwe.b;
                    if (eweVar2 != null) {
                        l = z5f.l(zzb, b7fVar, r2fVar, vafVar2, eweVar2, c5f.a);
                    } else {
                        knb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = z5f.l(zzb, x6f.a, h2f.a, o8f.c, null, c5f.a);
                }
                f8f f8fVar2 = (f8f) concurrentHashMap.putIfAbsent(cls, l);
                if (f8fVar2 != null) {
                    return f8fVar2;
                }
                return l;
            }
            return f8fVar;
        }
        h7d.j("messageType");
        return null;
    }
}
