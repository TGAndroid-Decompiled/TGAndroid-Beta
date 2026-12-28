package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class gyh {
    public static final gyh c = new gyh();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final pp6 a = new pp6((byte) 1);

    public final zyh a(Class cls) {
        boolean z;
        zyh l;
        Class cls2;
        Charset charset = hqh.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            zyh zyhVar = (zyh) concurrentHashMap.get(cls);
            if (zyhVar == null) {
                Class cls3 = hzh.a;
                if (!oph.class.isAssignableFrom(cls) && (cls2 = hzh.a) != null && !cls2.isAssignableFrom(cls)) {
                    ji6.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                tyh zzb = ((wuh) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (oph.class.isAssignableFrom(cls)) {
                        l = new axh(hzh.d, gnh.a, zzb.a);
                    } else {
                        o1i o1iVar = hzh.b;
                        xmh xmhVar = gnh.b;
                        if (xmhVar != null) {
                            l = new axh(o1iVar, xmhVar, zzb.a);
                        } else {
                            vce.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (oph.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = swh.l(zzb, rxh.b, ath.b, hzh.d, gnh.a, vvh.b);
                    } else {
                        l = swh.l(zzb, rxh.b, ath.b, hzh.d, null, vvh.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    vxh vxhVar = rxh.a;
                    kth kthVar = ath.a;
                    o1i o1iVar2 = hzh.b;
                    xmh xmhVar2 = gnh.b;
                    if (xmhVar2 != null) {
                        l = swh.l(zzb, vxhVar, kthVar, o1iVar2, xmhVar2, vvh.a);
                    } else {
                        vce.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = swh.l(zzb, rxh.a, ath.a, hzh.c, null, vvh.a);
                }
                zyh zyhVar2 = (zyh) concurrentHashMap.putIfAbsent(cls, l);
                if (zyhVar2 != null) {
                    return zyhVar2;
                }
                return l;
            }
            return zyhVar;
        }
        i1g.h("messageType");
        return null;
    }
}
