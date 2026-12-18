package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class fmf {
    public static final fmf c = new fmf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final uu6 a = new uu6((byte) 1);

    public final xmf a(Class cls) {
        boolean z;
        xmf l;
        Class cls2;
        Charset charset = hef.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            xmf xmfVar = (xmf) concurrentHashMap.get(cls);
            if (xmfVar == null) {
                Class cls3 = fnf.a;
                if (!odf.class.isAssignableFrom(cls) && (cls2 = fnf.a) != null && !cls2.isAssignableFrom(cls)) {
                    nn6.k("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                smf zzb = ((wif) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (odf.class.isAssignableFrom(cls)) {
                        l = new zkf(fnf.d, gbf.a, zzb.a);
                    } else {
                        mpf mpfVar = fnf.b;
                        xaf xafVar = gbf.b;
                        if (xafVar != null) {
                            l = new zkf(mpfVar, xafVar, zzb.a);
                        } else {
                            wzb.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (odf.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = rkf.l(zzb, qlf.b, ahf.b, fnf.d, gbf.a, vjf.b);
                    } else {
                        l = rkf.l(zzb, qlf.b, ahf.b, fnf.d, null, vjf.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    ulf ulfVar = qlf.a;
                    khf khfVar = ahf.a;
                    mpf mpfVar2 = fnf.b;
                    xaf xafVar2 = gbf.b;
                    if (xafVar2 != null) {
                        l = rkf.l(zzb, ulfVar, khfVar, mpfVar2, xafVar2, vjf.a);
                    } else {
                        wzb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = rkf.l(zzb, qlf.a, ahf.a, fnf.c, null, vjf.a);
                }
                xmf xmfVar2 = (xmf) concurrentHashMap.putIfAbsent(cls, l);
                if (xmfVar2 != null) {
                    return xmfVar2;
                }
                return l;
            }
            return xmfVar;
        }
        ild.c("messageType");
        return null;
    }
}
