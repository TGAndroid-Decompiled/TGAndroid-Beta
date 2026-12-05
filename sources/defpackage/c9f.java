package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class c9f {
    public static final c9f c = new c9f();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ng9 a = new ng9((byte) 2);

    public final u9f a(Class cls) {
        boolean z;
        u9f l;
        Class cls2;
        Charset charset = e1f.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            u9f u9fVar = (u9f) concurrentHashMap.get(cls);
            if (u9fVar == null) {
                Class cls3 = caf.a;
                if (!l0f.class.isAssignableFrom(cls) && (cls2 = caf.a) != null && !cls2.isAssignableFrom(cls)) {
                    zf6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                p9f zzb = ((t5f) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (l0f.class.isAssignableFrom(cls)) {
                        l = new v7f(caf.d, dye.a, zzb.a);
                    } else {
                        jcf jcfVar = caf.b;
                        uxe uxeVar = dye.b;
                        if (uxeVar != null) {
                            l = new v7f(jcfVar, uxeVar, zzb.a);
                        } else {
                            xob.c("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (l0f.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = o7f.l(zzb, m8f.b, x3f.b, caf.d, dye.a, s6f.b);
                    } else {
                        l = o7f.l(zzb, m8f.b, x3f.b, caf.d, null, s6f.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    q8f q8fVar = m8f.a;
                    h4f h4fVar = x3f.a;
                    jcf jcfVar2 = caf.b;
                    uxe uxeVar2 = dye.b;
                    if (uxeVar2 != null) {
                        l = o7f.l(zzb, q8fVar, h4fVar, jcfVar2, uxeVar2, s6f.a);
                    } else {
                        xob.c("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = o7f.l(zzb, m8f.a, x3f.a, caf.c, null, s6f.a);
                }
                u9f u9fVar2 = (u9f) concurrentHashMap.putIfAbsent(cls, l);
                if (u9fVar2 != null) {
                    return u9fVar2;
                }
                return l;
            }
            return u9fVar;
        }
        b8d.i("messageType");
        return null;
    }
}
