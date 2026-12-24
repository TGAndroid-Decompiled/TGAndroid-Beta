package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class c9g {
    public static final c9g c = new c9g();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final fxd a = new fxd((byte) 2);

    public final f9g a(Class cls) {
        boolean z;
        f9g j;
        Class cls2;
        Charset charset = q7g.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            f9g f9gVar = (f9g) concurrentHashMap.get(cls);
            if (f9gVar == null) {
                Class cls3 = g9g.a;
                if (!h7g.class.isAssignableFrom(cls) && (cls2 = g9g.a) != null && !cls2.isAssignableFrom(cls)) {
                    wo6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                e9g zzb = ((m8g) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (h7g.class.isAssignableFrom(cls)) {
                        j = new y8g(g9g.c, b7g.a, zzb.a);
                    } else {
                        p9g p9gVar = g9g.b;
                        a7g a7gVar = b7g.b;
                        if (a7gVar != null) {
                            j = new y8g(p9gVar, a7gVar, zzb.a);
                        } else {
                            w5c.h("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (h7g.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = a9g.a;
                        i8g i8gVar = k8g.b;
                        p9g p9gVar2 = g9g.c;
                        a7g a7gVar2 = b7g.a;
                        int i2 = o8g.a;
                        j = x8g.j(zzb, i8gVar, p9gVar2, a7gVar2);
                    } else {
                        int i3 = a9g.a;
                        i8g i8gVar2 = k8g.b;
                        p9g p9gVar3 = g9g.c;
                        int i4 = o8g.a;
                        j = x8g.j(zzb, i8gVar2, p9gVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = a9g.a;
                    g8g g8gVar = k8g.a;
                    p9g p9gVar4 = g9g.b;
                    a7g a7gVar3 = b7g.b;
                    if (a7gVar3 != null) {
                        int i6 = o8g.a;
                        j = x8g.j(zzb, g8gVar, p9gVar4, a7gVar3);
                    } else {
                        w5c.h("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = a9g.a;
                    g8g g8gVar2 = k8g.a;
                    p9g p9gVar5 = g9g.b;
                    int i8 = o8g.a;
                    j = x8g.j(zzb, g8gVar2, p9gVar5, null);
                }
                f9g f9gVar2 = (f9g) concurrentHashMap.putIfAbsent(cls, j);
                if (f9gVar2 == null) {
                    return j;
                }
                return f9gVar2;
            }
            return f9gVar;
        }
        uod.j("messageType");
        return null;
    }
}
