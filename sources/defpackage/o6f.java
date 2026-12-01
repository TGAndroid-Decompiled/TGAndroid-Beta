package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class o6f {
    public static final o6f c = new o6f();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final xl6 a = new xl6((byte) 1);

    public final g7f a(Class cls) {
        boolean z;
        g7f l;
        Class cls2;
        Charset charset = qye.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            g7f g7fVar = (g7f) concurrentHashMap.get(cls);
            if (g7fVar == null) {
                Class cls3 = o7f.a;
                if (!xxe.class.isAssignableFrom(cls) && (cls2 = o7f.a) != null && !cls2.isAssignableFrom(cls)) {
                    te6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                b7f zzb = ((f3f) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (xxe.class.isAssignableFrom(cls)) {
                        l = new h5f(o7f.d, pve.a, zzb.a);
                    } else {
                        v9f v9fVar = o7f.b;
                        gve gveVar = pve.b;
                        if (gveVar != null) {
                            l = new h5f(v9fVar, gveVar, zzb.a);
                        } else {
                            rmb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (xxe.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = a5f.l(zzb, y5f.b, j1f.b, o7f.d, pve.a, e4f.b);
                    } else {
                        l = a5f.l(zzb, y5f.b, j1f.b, o7f.d, null, e4f.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    c6f c6fVar = y5f.a;
                    t1f t1fVar = j1f.a;
                    v9f v9fVar2 = o7f.b;
                    gve gveVar2 = pve.b;
                    if (gveVar2 != null) {
                        l = a5f.l(zzb, c6fVar, t1fVar, v9fVar2, gveVar2, e4f.a);
                    } else {
                        rmb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = a5f.l(zzb, y5f.a, j1f.a, o7f.c, null, e4f.a);
                }
                g7f g7fVar2 = (g7f) concurrentHashMap.putIfAbsent(cls, l);
                if (g7fVar2 != null) {
                    return g7fVar2;
                }
                return l;
            }
            return g7fVar;
        }
        u5d.j("messageType");
        return null;
    }
}
