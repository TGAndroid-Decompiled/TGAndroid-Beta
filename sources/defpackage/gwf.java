package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class gwf {
    public static final gwf c = new gwf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final akd a = new akd((byte) 2);

    public final jwf a(Class cls) {
        boolean z;
        jwf j;
        Class cls2;
        Charset charset = uuf.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            jwf jwfVar = (jwf) concurrentHashMap.get(cls);
            if (jwfVar == null) {
                Class cls3 = kwf.a;
                if (!luf.class.isAssignableFrom(cls) && (cls2 = kwf.a) != null && !cls2.isAssignableFrom(cls)) {
                    gi6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                iwf zzb = ((qvf) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (luf.class.isAssignableFrom(cls)) {
                        j = new cwf(kwf.c, fuf.a, zzb.a);
                    } else {
                        twf twfVar = kwf.b;
                        euf eufVar = fuf.b;
                        if (eufVar != null) {
                            j = new cwf(twfVar, eufVar, zzb.a);
                        } else {
                            prb.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (luf.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = ewf.a;
                        mvf mvfVar = ovf.b;
                        twf twfVar2 = kwf.c;
                        euf eufVar2 = fuf.a;
                        int i2 = svf.a;
                        j = bwf.j(zzb, mvfVar, twfVar2, eufVar2);
                    } else {
                        int i3 = ewf.a;
                        mvf mvfVar2 = ovf.b;
                        twf twfVar3 = kwf.c;
                        int i4 = svf.a;
                        j = bwf.j(zzb, mvfVar2, twfVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = ewf.a;
                    kvf kvfVar = ovf.a;
                    twf twfVar4 = kwf.b;
                    euf eufVar3 = fuf.b;
                    if (eufVar3 != null) {
                        int i6 = svf.a;
                        j = bwf.j(zzb, kvfVar, twfVar4, eufVar3);
                    } else {
                        prb.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = ewf.a;
                    kvf kvfVar2 = ovf.a;
                    twf twfVar5 = kwf.b;
                    int i8 = svf.a;
                    j = bwf.j(zzb, kvfVar2, twfVar5, null);
                }
                jwf jwfVar2 = (jwf) concurrentHashMap.putIfAbsent(cls, j);
                if (jwfVar2 == null) {
                    return j;
                }
                return jwfVar2;
            }
            return jwfVar;
        }
        xad.f("messageType");
        return null;
    }
}
