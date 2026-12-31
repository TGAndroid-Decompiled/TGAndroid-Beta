package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class o9i {
    public static final o9i c = new o9i();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final tm6 a = new tm6((byte) 1);

    public final gai a(Class cls) {
        boolean z;
        gai l;
        Class cls2;
        Charset charset = p1i.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            gai gaiVar = (gai) concurrentHashMap.get(cls);
            if (gaiVar == null) {
                Class cls3 = oai.a;
                if (!w0i.class.isAssignableFrom(cls) && (cls2 = oai.a) != null && !cls2.isAssignableFrom(cls)) {
                    qf6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                bai zzb = ((d6i) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (w0i.class.isAssignableFrom(cls)) {
                        l = new h8i(oai.d, oyh.a, zzb.a);
                    } else {
                        uci uciVar = oai.b;
                        fyh fyhVar = oyh.b;
                        if (fyhVar != null) {
                            l = new h8i(uciVar, fyhVar, zzb.a);
                        } else {
                            une.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (w0i.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = z7i.l(zzb, y8i.b, i4i.b, oai.d, oyh.a, c7i.b);
                    } else {
                        l = z7i.l(zzb, y8i.b, i4i.b, oai.d, null, c7i.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    c9i c9iVar = y8i.a;
                    s4i s4iVar = i4i.a;
                    uci uciVar2 = oai.b;
                    fyh fyhVar2 = oyh.b;
                    if (fyhVar2 != null) {
                        l = z7i.l(zzb, c9iVar, s4iVar, uciVar2, fyhVar2, c7i.a);
                    } else {
                        une.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = z7i.l(zzb, y8i.a, i4i.a, oai.c, null, c7i.a);
                }
                gai gaiVar2 = (gai) concurrentHashMap.putIfAbsent(cls, l);
                if (gaiVar2 != null) {
                    return gaiVar2;
                }
                return l;
            }
            return gaiVar;
        }
        scg.i("messageType");
        return null;
    }
}
