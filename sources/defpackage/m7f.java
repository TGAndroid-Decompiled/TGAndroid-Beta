package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class m7f {
    public static final m7f c = new m7f();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final hf9 a = new hf9((byte) 2);

    public final e8f a(Class cls) {
        boolean z;
        e8f l;
        Class cls2;
        Charset charset = nze.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            e8f e8fVar = (e8f) concurrentHashMap.get(cls);
            if (e8fVar == null) {
                Class cls3 = n8f.a;
                if (!uye.class.isAssignableFrom(cls) && (cls2 = n8f.a) != null && !cls2.isAssignableFrom(cls)) {
                    nf6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                z7f zzb = ((c4f) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (uye.class.isAssignableFrom(cls)) {
                        l = new f6f(n8f.d, mwe.a, zzb.a);
                    } else {
                        uaf uafVar = n8f.b;
                        dwe dweVar = mwe.b;
                        if (dweVar != null) {
                            l = new f6f(uafVar, dweVar, zzb.a);
                        } else {
                            jnb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (uye.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = y5f.l(zzb, w6f.b, g2f.b, n8f.d, mwe.a, b5f.b);
                    } else {
                        l = y5f.l(zzb, w6f.b, g2f.b, n8f.d, null, b5f.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    a7f a7fVar = w6f.a;
                    q2f q2fVar = g2f.a;
                    uaf uafVar2 = n8f.b;
                    dwe dweVar2 = mwe.b;
                    if (dweVar2 != null) {
                        l = y5f.l(zzb, a7fVar, q2fVar, uafVar2, dweVar2, b5f.a);
                    } else {
                        jnb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = y5f.l(zzb, w6f.a, g2f.a, n8f.c, null, b5f.a);
                }
                e8f e8fVar2 = (e8f) concurrentHashMap.putIfAbsent(cls, l);
                if (e8fVar2 != null) {
                    return e8fVar2;
                }
                return l;
            }
            return e8fVar;
        }
        g7d.j("messageType");
        return null;
    }
}
