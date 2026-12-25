package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class jnf {
    public static final jnf c = new jnf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final bw6 a = new bw6((byte) 1);

    public final bof a(Class cls) {
        boolean z;
        bof l;
        Class cls2;
        Charset charset = lff.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            bof bofVar = (bof) concurrentHashMap.get(cls);
            if (bofVar == null) {
                Class cls3 = jof.a;
                if (!sef.class.isAssignableFrom(cls) && (cls2 = jof.a) != null && !cls2.isAssignableFrom(cls)) {
                    to6.k("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                wnf zzb = ((akf) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (sef.class.isAssignableFrom(cls)) {
                        l = new dmf(jof.d, kcf.a, zzb.a);
                    } else {
                        qqf qqfVar = jof.b;
                        bcf bcfVar = kcf.b;
                        if (bcfVar != null) {
                            l = new dmf(qqfVar, bcfVar, zzb.a);
                        } else {
                            qac.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (sef.class.isAssignableFrom(cls)) {
                    if ((zzb.d & 1) == 1) {
                        l = wlf.l(zzb, umf.b, eif.b, jof.d, kcf.a, zkf.b);
                    } else {
                        l = wlf.l(zzb, umf.b, eif.b, jof.d, null, zkf.b);
                    }
                } else if ((zzb.d & 1) == 1) {
                    ymf ymfVar = umf.a;
                    oif oifVar = eif.a;
                    qqf qqfVar2 = jof.b;
                    bcf bcfVar2 = kcf.b;
                    if (bcfVar2 != null) {
                        l = wlf.l(zzb, ymfVar, oifVar, qqfVar2, bcfVar2, zkf.a);
                    } else {
                        qac.g("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    l = wlf.l(zzb, umf.a, eif.a, jof.c, null, zkf.a);
                }
                bof bofVar2 = (bof) concurrentHashMap.putIfAbsent(cls, l);
                if (bofVar2 != null) {
                    return bofVar2;
                }
                return l;
            }
            return bofVar;
        }
        pod.j("messageType");
        return null;
    }
}
