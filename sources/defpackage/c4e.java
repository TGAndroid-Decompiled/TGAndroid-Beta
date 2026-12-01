package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class c4e {
    public static final c4e c = new c4e();
    public final ryd a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public c4e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        ryd rydVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                rydVar = (ryd) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                rydVar = null;
            }
            if (rydVar != null) {
                break;
            }
        }
        this.a = rydVar == null ? new ryd() : rydVar;
    }

    public final e5e a(Class cls) {
        boolean z;
        w2e w2eVar;
        cxd cxdVar;
        s8e s8eVar;
        tpd tpdVar;
        g0e g0eVar;
        e5e n;
        Class cls2;
        Charset charset = otd.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            e5e e5eVar = (e5e) concurrentHashMap.get(cls);
            if (e5eVar == null) {
                ryd rydVar = this.a;
                rydVar.getClass();
                Class cls3 = p5e.a;
                if (!ftd.class.isAssignableFrom(cls) && (cls2 = p5e.a) != null && !cls2.isAssignableFrom(cls)) {
                    ue6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                o4e zzb = rydVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (ftd.class.isAssignableFrom(cls)) {
                        n = new g2e(p5e.d, cqd.a, zzb.a);
                    } else {
                        s8e s8eVar2 = p5e.b;
                        tpd tpdVar2 = cqd.b;
                        if (tpdVar2 != null) {
                            n = new g2e(s8eVar2, tpdVar2, zzb.a);
                        } else {
                            qmb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (ftd.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        w2eVar = d3e.b;
                        if (i == 1) {
                            cxdVar = cxd.b;
                            s8eVar = p5e.d;
                            tpdVar = cqd.a;
                        } else {
                            cxdVar = cxd.b;
                            s8eVar = p5e.d;
                            tpdVar = null;
                        }
                        g0eVar = m0e.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            w2eVar = d3e.a;
                            cxdVar = cxd.a;
                            s8eVar = p5e.b;
                            tpdVar = cqd.b;
                            if (tpdVar == null) {
                                qmb.g("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            w2eVar = d3e.a;
                            cxdVar = cxd.a;
                            s8eVar = p5e.c;
                            tpdVar = null;
                        }
                        g0eVar = m0e.a;
                    }
                    n = u1e.n(zzb, w2eVar, cxdVar, s8eVar, tpdVar, g0eVar);
                }
                e5e e5eVar2 = (e5e) concurrentHashMap.putIfAbsent(cls, n);
                if (e5eVar2 != null) {
                    return e5eVar2;
                }
                return n;
            }
            return e5eVar;
        }
        s5d.j("messageType");
        return null;
    }
}
