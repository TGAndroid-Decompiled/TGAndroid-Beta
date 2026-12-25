package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class t7g {
    public static final t7g c = new t7g();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final wvd a = new wvd((byte) 2);

    public final w7g a(Class cls) {
        boolean z;
        w7g j;
        Class cls2;
        Charset charset = h6g.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            w7g w7gVar = (w7g) concurrentHashMap.get(cls);
            if (w7gVar == null) {
                Class cls3 = x7g.a;
                if (!y5g.class.isAssignableFrom(cls) && (cls2 = x7g.a) != null && !cls2.isAssignableFrom(cls)) {
                    to6.k("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                v7g zzb = ((d7g) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (y5g.class.isAssignableFrom(cls)) {
                        j = new p7g(x7g.c, s5g.a, zzb.a);
                    } else {
                        g8g g8gVar = x7g.b;
                        r5g r5gVar = s5g.b;
                        if (r5gVar != null) {
                            j = new p7g(g8gVar, r5gVar, zzb.a);
                        } else {
                            qac.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (y5g.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = r7g.a;
                        z6g z6gVar = b7g.b;
                        g8g g8gVar2 = x7g.c;
                        r5g r5gVar2 = s5g.a;
                        int i2 = f7g.a;
                        j = o7g.j(zzb, z6gVar, g8gVar2, r5gVar2);
                    } else {
                        int i3 = r7g.a;
                        z6g z6gVar2 = b7g.b;
                        g8g g8gVar3 = x7g.c;
                        int i4 = f7g.a;
                        j = o7g.j(zzb, z6gVar2, g8gVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = r7g.a;
                    x6g x6gVar = b7g.a;
                    g8g g8gVar4 = x7g.b;
                    r5g r5gVar3 = s5g.b;
                    if (r5gVar3 != null) {
                        int i6 = f7g.a;
                        j = o7g.j(zzb, x6gVar, g8gVar4, r5gVar3);
                    } else {
                        qac.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = r7g.a;
                    x6g x6gVar2 = b7g.a;
                    g8g g8gVar5 = x7g.b;
                    int i8 = f7g.a;
                    j = o7g.j(zzb, x6gVar2, g8gVar5, null);
                }
                w7g w7gVar2 = (w7g) concurrentHashMap.putIfAbsent(cls, j);
                if (w7gVar2 == null) {
                    return j;
                }
                return w7gVar2;
            }
            return w7gVar;
        }
        pod.j("messageType");
        return null;
    }
}
