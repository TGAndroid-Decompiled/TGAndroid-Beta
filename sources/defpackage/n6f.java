package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class n6f {
    public static final n6f c = new n6f();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final yl6 a = new yl6((byte) 1);

    public final f7f a(Class cls) {
        boolean z;
        f7f l;
        Class cls2;
        Charset charset = pye.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            f7f f7fVar = (f7f) concurrentHashMap.get(cls);
            if (f7fVar == null) {
                Class cls3 = n7f.a;
                if (!wxe.class.isAssignableFrom(cls) && (cls2 = n7f.a) != null && !cls2.isAssignableFrom(cls)) {
                    ue6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                a7f zzb = ((e3f) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (wxe.class.isAssignableFrom(cls)) {
                        l = new g5f(n7f.d, ove.a, zzb.a);
                    } else {
                        u9f u9fVar = n7f.b;
                        fve fveVar = ove.b;
                        if (fveVar != null) {
                            l = new g5f(u9fVar, fveVar, zzb.a);
                        } else {
                            qmb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (wxe.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = z4f.l(zzb, x5f.b, i1f.b, n7f.d, ove.a, d4f.b);
                    } else {
                        l = z4f.l(zzb, x5f.b, i1f.b, n7f.d, null, d4f.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    b6f b6fVar = x5f.a;
                    s1f s1fVar = i1f.a;
                    u9f u9fVar2 = n7f.b;
                    fve fveVar2 = ove.b;
                    if (fveVar2 != null) {
                        l = z4f.l(zzb, b6fVar, s1fVar, u9fVar2, fveVar2, d4f.a);
                    } else {
                        qmb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = z4f.l(zzb, x5f.a, i1f.a, n7f.c, null, d4f.a);
                }
                f7f f7fVar2 = (f7f) concurrentHashMap.putIfAbsent(cls, l);
                if (f7fVar2 != null) {
                    return f7fVar2;
                }
                return l;
            }
            return f7fVar;
        }
        s5d.j("messageType");
        return null;
    }
}
