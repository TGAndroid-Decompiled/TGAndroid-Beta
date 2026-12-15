package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class lbf {
    public static final lbf c = new lbf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ui9 a = new ui9((byte) 2);

    public final dcf a(Class cls) {
        boolean z;
        dcf l;
        Class cls2;
        Charset charset = m3f.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            dcf dcfVar = (dcf) concurrentHashMap.get(cls);
            if (dcfVar == null) {
                Class cls3 = lcf.a;
                if (!t2f.class.isAssignableFrom(cls) && (cls2 = lcf.a) != null && !cls2.isAssignableFrom(cls)) {
                    ei6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                ybf zzb = ((b8f) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (t2f.class.isAssignableFrom(cls)) {
                        l = new faf(lcf.d, l0f.a, zzb.a);
                    } else {
                        sef sefVar = lcf.b;
                        c0f c0fVar = l0f.b;
                        if (c0fVar != null) {
                            l = new faf(sefVar, c0fVar, zzb.a);
                        } else {
                            irb.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (t2f.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = x9f.l(zzb, vaf.b, f6f.b, lcf.d, l0f.a, a9f.b);
                    } else {
                        l = x9f.l(zzb, vaf.b, f6f.b, lcf.d, null, a9f.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    zaf zafVar = vaf.a;
                    p6f p6fVar = f6f.a;
                    sef sefVar2 = lcf.b;
                    c0f c0fVar2 = l0f.b;
                    if (c0fVar2 != null) {
                        l = x9f.l(zzb, zafVar, p6fVar, sefVar2, c0fVar2, a9f.a);
                    } else {
                        irb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = x9f.l(zzb, vaf.a, f6f.a, lcf.c, null, a9f.a);
                }
                dcf dcfVar2 = (dcf) concurrentHashMap.putIfAbsent(cls, l);
                if (dcfVar2 != null) {
                    return dcfVar2;
                }
                return l;
            }
            return dcfVar;
        }
        oad.f("messageType");
        return null;
    }
}
