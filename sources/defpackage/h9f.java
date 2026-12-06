package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class h9f {
    public static final h9f c = new h9f();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final in6 a = new in6((byte) 1);

    public final z9f a(Class cls) {
        boolean z;
        z9f l;
        Class cls2;
        Charset charset = i1f.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            z9f z9fVar = (z9f) concurrentHashMap.get(cls);
            if (z9fVar == null) {
                Class cls3 = iaf.a;
                if (!p0f.class.isAssignableFrom(cls) && (cls2 = iaf.a) != null && !cls2.isAssignableFrom(cls)) {
                    eg6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                u9f zzb = ((x5f) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (p0f.class.isAssignableFrom(cls)) {
                        l = new a8f(iaf.d, hye.a, zzb.a);
                    } else {
                        pcf pcfVar = iaf.b;
                        yxe yxeVar = hye.b;
                        if (yxeVar != null) {
                            l = new a8f(pcfVar, yxeVar, zzb.a);
                        } else {
                            fpb.c("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (p0f.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = t7f.l(zzb, r8f.b, b4f.b, iaf.d, hye.a, w6f.b);
                    } else {
                        l = t7f.l(zzb, r8f.b, b4f.b, iaf.d, null, w6f.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    v8f v8fVar = r8f.a;
                    l4f l4fVar = b4f.a;
                    pcf pcfVar2 = iaf.b;
                    yxe yxeVar2 = hye.b;
                    if (yxeVar2 != null) {
                        l = t7f.l(zzb, v8fVar, l4fVar, pcfVar2, yxeVar2, w6f.a);
                    } else {
                        fpb.c("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = t7f.l(zzb, r8f.a, b4f.a, iaf.c, null, w6f.a);
                }
                z9f z9fVar2 = (z9f) concurrentHashMap.putIfAbsent(cls, l);
                if (z9fVar2 != null) {
                    return z9fVar2;
                }
                return l;
            }
            return z9fVar;
        }
        i8d.i("messageType");
        return null;
    }
}
