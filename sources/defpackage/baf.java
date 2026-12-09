package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class baf {
    public static final baf c = new baf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final oo6 a = new oo6((byte) 1);

    public final taf a(Class cls) {
        boolean z;
        taf l;
        Class cls2;
        Charset charset = c2f.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            taf tafVar = (taf) concurrentHashMap.get(cls);
            if (tafVar == null) {
                Class cls3 = bbf.a;
                if (!j1f.class.isAssignableFrom(cls) && (cls2 = bbf.a) != null && !cls2.isAssignableFrom(cls)) {
                    jh6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                oaf zzb = ((r6f) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (j1f.class.isAssignableFrom(cls)) {
                        l = new v8f(bbf.d, bze.a, zzb.a);
                    } else {
                        idf idfVar = bbf.b;
                        sye syeVar = bze.b;
                        if (syeVar != null) {
                            l = new v8f(idfVar, syeVar, zzb.a);
                        } else {
                            bqb.d("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (j1f.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = n8f.l(zzb, l9f.b, v4f.b, bbf.d, bze.a, q7f.b);
                    } else {
                        l = n8f.l(zzb, l9f.b, v4f.b, bbf.d, null, q7f.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    p9f p9fVar = l9f.a;
                    f5f f5fVar = v4f.a;
                    idf idfVar2 = bbf.b;
                    sye syeVar2 = bze.b;
                    if (syeVar2 != null) {
                        l = n8f.l(zzb, p9fVar, f5fVar, idfVar2, syeVar2, q7f.a);
                    } else {
                        bqb.d("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = n8f.l(zzb, l9f.a, v4f.a, bbf.c, null, q7f.a);
                }
                taf tafVar2 = (taf) concurrentHashMap.putIfAbsent(cls, l);
                if (tafVar2 != null) {
                    return tafVar2;
                }
                return l;
            }
            return tafVar;
        }
        c9d.i("messageType");
        return null;
    }
}
