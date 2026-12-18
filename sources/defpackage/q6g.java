package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class q6g {
    public static final q6g c = new q6g();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final sud a = new sud((byte) 2);

    public final t6g a(Class cls) {
        boolean z;
        t6g j;
        Class cls2;
        Charset charset = e5g.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            t6g t6gVar = (t6g) concurrentHashMap.get(cls);
            if (t6gVar == null) {
                Class cls3 = u6g.a;
                if (!v4g.class.isAssignableFrom(cls) && (cls2 = u6g.a) != null && !cls2.isAssignableFrom(cls)) {
                    nn6.k("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                s6g zzb = ((a6g) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (v4g.class.isAssignableFrom(cls)) {
                        j = new m6g(u6g.c, p4g.a, zzb.a);
                    } else {
                        d7g d7gVar = u6g.b;
                        o4g o4gVar = p4g.b;
                        if (o4gVar != null) {
                            j = new m6g(d7gVar, o4gVar, zzb.a);
                        } else {
                            wzb.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (v4g.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = o6g.a;
                        w5g w5gVar = y5g.b;
                        d7g d7gVar2 = u6g.c;
                        o4g o4gVar2 = p4g.a;
                        int i2 = c6g.a;
                        j = l6g.j(zzb, w5gVar, d7gVar2, o4gVar2);
                    } else {
                        int i3 = o6g.a;
                        w5g w5gVar2 = y5g.b;
                        d7g d7gVar3 = u6g.c;
                        int i4 = c6g.a;
                        j = l6g.j(zzb, w5gVar2, d7gVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = o6g.a;
                    u5g u5gVar = y5g.a;
                    d7g d7gVar4 = u6g.b;
                    o4g o4gVar3 = p4g.b;
                    if (o4gVar3 != null) {
                        int i6 = c6g.a;
                        j = l6g.j(zzb, u5gVar, d7gVar4, o4gVar3);
                    } else {
                        wzb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = o6g.a;
                    u5g u5gVar2 = y5g.a;
                    d7g d7gVar5 = u6g.b;
                    int i8 = c6g.a;
                    j = l6g.j(zzb, u5gVar2, d7gVar5, null);
                }
                t6g t6gVar2 = (t6g) concurrentHashMap.putIfAbsent(cls, j);
                if (t6gVar2 == null) {
                    return j;
                }
                return t6gVar2;
            }
            return t6gVar;
        }
        ild.c("messageType");
        return null;
    }
}
