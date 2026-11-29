package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class f4f {
    public static final f4f c = new f4f();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final rk6 a = new rk6((byte) 1);

    public final x4f a(Class cls) {
        boolean z;
        x4f l;
        Class cls2;
        Charset charset = gwe.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            x4f x4fVar = (x4f) concurrentHashMap.get(cls);
            if (x4fVar == null) {
                Class cls3 = f5f.a;
                if (!nve.class.isAssignableFrom(cls) && (cls2 = f5f.a) != null && !cls2.isAssignableFrom(cls)) {
                    no5.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                s4f zzb = ((v0f) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (nve.class.isAssignableFrom(cls)) {
                        l = new y2f(f5f.d, fte.a, zzb.a);
                    } else {
                        m7f m7fVar = f5f.b;
                        wse wseVar = fte.b;
                        if (wseVar != null) {
                            l = new y2f(m7fVar, wseVar, zzb.a);
                        } else {
                            okb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (nve.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = r2f.l(zzb, p3f.b, zye.b, f5f.d, fte.a, u1f.b);
                    } else {
                        l = r2f.l(zzb, p3f.b, zye.b, f5f.d, null, u1f.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    t3f t3fVar = p3f.a;
                    jze jzeVar = zye.a;
                    m7f m7fVar2 = f5f.b;
                    wse wseVar2 = fte.b;
                    if (wseVar2 != null) {
                        l = r2f.l(zzb, t3fVar, jzeVar, m7fVar2, wseVar2, u1f.a);
                    } else {
                        okb.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = r2f.l(zzb, p3f.a, zye.a, f5f.c, null, u1f.a);
                }
                x4f x4fVar2 = (x4f) concurrentHashMap.putIfAbsent(cls, l);
                if (x4fVar2 != null) {
                    return x4fVar2;
                }
                return l;
            }
            return x4fVar;
        }
        w3d.j("messageType");
        return null;
    }
}
