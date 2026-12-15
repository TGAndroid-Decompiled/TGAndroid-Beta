package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class vbf {
    public static final vbf c = new vbf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final xi9 a = new xi9((byte) 2);

    public final ncf a(Class cls) {
        boolean z;
        ncf l;
        Class cls2;
        Charset charset = w3f.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            ncf ncfVar = (ncf) concurrentHashMap.get(cls);
            if (ncfVar == null) {
                Class cls3 = vcf.a;
                if (!d3f.class.isAssignableFrom(cls) && (cls2 = vcf.a) != null && !cls2.isAssignableFrom(cls)) {
                    gi6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                icf zzb = ((l8f) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (d3f.class.isAssignableFrom(cls)) {
                        l = new paf(vcf.d, v0f.a, zzb.a);
                    } else {
                        cff cffVar = vcf.b;
                        m0f m0fVar = v0f.b;
                        if (m0fVar != null) {
                            l = new paf(cffVar, m0fVar, zzb.a);
                        } else {
                            prb.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (d3f.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = haf.l(zzb, fbf.b, p6f.b, vcf.d, v0f.a, k9f.b);
                    } else {
                        l = haf.l(zzb, fbf.b, p6f.b, vcf.d, null, k9f.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    jbf jbfVar = fbf.a;
                    z6f z6fVar = p6f.a;
                    cff cffVar2 = vcf.b;
                    m0f m0fVar2 = v0f.b;
                    if (m0fVar2 != null) {
                        l = haf.l(zzb, jbfVar, z6fVar, cffVar2, m0fVar2, k9f.a);
                    } else {
                        prb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = haf.l(zzb, fbf.a, p6f.a, vcf.c, null, k9f.a);
                }
                ncf ncfVar2 = (ncf) concurrentHashMap.putIfAbsent(cls, l);
                if (ncfVar2 != null) {
                    return ncfVar2;
                }
                return l;
            }
            return ncfVar;
        }
        xad.f("messageType");
        return null;
    }
}
