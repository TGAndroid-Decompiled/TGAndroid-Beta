package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class dof {
    public static final dof c = new dof();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final wbd a = new wbd((byte) 2);

    public final gof a(Class cls) {
        boolean z;
        gof j;
        Class cls2;
        Charset charset = rmf.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            gof gofVar = (gof) concurrentHashMap.get(cls);
            if (gofVar == null) {
                Class cls3 = hof.a;
                if (!imf.class.isAssignableFrom(cls) && (cls2 = hof.a) != null && !cls2.isAssignableFrom(cls)) {
                    kr5.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                fof zzb = ((nnf) this.a.b).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (imf.class.isAssignableFrom(cls)) {
                        j = new znf(hof.c, cmf.a, zzb.a);
                    } else {
                        qof qofVar = hof.b;
                        bmf bmfVar = cmf.b;
                        if (bmfVar != null) {
                            j = new znf(qofVar, bmfVar, zzb.a);
                        } else {
                            wtb.i("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (imf.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = bof.a;
                        jnf jnfVar = lnf.b;
                        qof qofVar2 = hof.c;
                        bmf bmfVar2 = cmf.a;
                        int i2 = pnf.a;
                        j = ynf.j(zzb, jnfVar, qofVar2, bmfVar2);
                    } else {
                        int i3 = bof.a;
                        jnf jnfVar2 = lnf.b;
                        qof qofVar3 = hof.c;
                        int i4 = pnf.a;
                        j = ynf.j(zzb, jnfVar2, qofVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = bof.a;
                    hnf hnfVar = lnf.a;
                    qof qofVar4 = hof.b;
                    bmf bmfVar3 = cmf.b;
                    if (bmfVar3 != null) {
                        int i6 = pnf.a;
                        j = ynf.j(zzb, hnfVar, qofVar4, bmfVar3);
                    } else {
                        wtb.i("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = bof.a;
                    hnf hnfVar2 = lnf.a;
                    qof qofVar5 = hof.b;
                    int i8 = pnf.a;
                    j = ynf.j(zzb, hnfVar2, qofVar5, null);
                }
                gof gofVar2 = (gof) concurrentHashMap.putIfAbsent(cls, j);
                if (gofVar2 == null) {
                    return j;
                }
                return gofVar2;
            }
            return gofVar;
        }
        m6d.h("messageType");
        return null;
    }
}
