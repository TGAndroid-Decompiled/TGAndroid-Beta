package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class hff {
    public static final hff c = new hff();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final cq6 a = new cq6((byte) 1);

    public final zff a(Class cls) {
        boolean z;
        zff l;
        Class cls2;
        Charset charset = i7f.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            zff zffVar = (zff) concurrentHashMap.get(cls);
            if (zffVar == null) {
                Class cls3 = hgf.a;
                if (!p6f.class.isAssignableFrom(cls) && (cls2 = hgf.a) != null && !cls2.isAssignableFrom(cls)) {
                    vi6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                uff zzb = ((xbf) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (p6f.class.isAssignableFrom(cls)) {
                        l = new aef(hgf.d, h4f.a, zzb.a);
                    } else {
                        oif oifVar = hgf.b;
                        y3f y3fVar = h4f.b;
                        if (y3fVar != null) {
                            l = new aef(oifVar, y3fVar, zzb.a);
                        } else {
                            cub.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (p6f.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = tdf.l(zzb, ref.b, baf.b, hgf.d, h4f.a, wcf.b);
                    } else {
                        l = tdf.l(zzb, ref.b, baf.b, hgf.d, null, wcf.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    vef vefVar = ref.a;
                    laf lafVar = baf.a;
                    oif oifVar2 = hgf.b;
                    y3f y3fVar2 = h4f.b;
                    if (y3fVar2 != null) {
                        l = tdf.l(zzb, vefVar, lafVar, oifVar2, y3fVar2, wcf.a);
                    } else {
                        cub.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = tdf.l(zzb, ref.a, baf.a, hgf.c, null, wcf.a);
                }
                zff zffVar2 = (zff) concurrentHashMap.putIfAbsent(cls, l);
                if (zffVar2 != null) {
                    return zffVar2;
                }
                return l;
            }
            return zffVar;
        }
        hed.f("messageType");
        return null;
    }
}
