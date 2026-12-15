package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class m9e {
    public static final m9e c = new m9e();
    public final c4e a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public m9e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        c4e c4eVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                c4eVar = (c4e) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                c4eVar = null;
            }
            if (c4eVar != null) {
                break;
            }
        }
        this.a = c4eVar == null ? new c4e() : c4eVar;
    }

    public final oae a(Class cls) {
        boolean z;
        h8e h8eVar;
        n2e n2eVar;
        cee ceeVar;
        dvd dvdVar;
        r5e r5eVar;
        oae n;
        Class cls2;
        Charset charset = yyd.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            oae oaeVar = (oae) concurrentHashMap.get(cls);
            if (oaeVar == null) {
                c4e c4eVar = this.a;
                c4eVar.getClass();
                Class cls3 = zae.a;
                if (!pyd.class.isAssignableFrom(cls) && (cls2 = zae.a) != null && !cls2.isAssignableFrom(cls)) {
                    hi6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                y9e zzb = c4eVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (pyd.class.isAssignableFrom(cls)) {
                        n = new r7e(zae.d, mvd.a, zzb.a);
                    } else {
                        cee ceeVar2 = zae.b;
                        dvd dvdVar2 = mvd.b;
                        if (dvdVar2 != null) {
                            n = new r7e(ceeVar2, dvdVar2, zzb.a);
                        } else {
                            trb.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (pyd.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        h8eVar = o8e.b;
                        if (i == 1) {
                            n2eVar = n2e.b;
                            ceeVar = zae.d;
                            dvdVar = mvd.a;
                        } else {
                            n2eVar = n2e.b;
                            ceeVar = zae.d;
                            dvdVar = null;
                        }
                        r5eVar = x5e.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            h8eVar = o8e.a;
                            n2eVar = n2e.a;
                            ceeVar = zae.b;
                            dvdVar = mvd.b;
                            if (dvdVar == null) {
                                trb.b("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            h8eVar = o8e.a;
                            n2eVar = n2e.a;
                            ceeVar = zae.c;
                            dvdVar = null;
                        }
                        r5eVar = x5e.a;
                    }
                    n = f7e.n(zzb, h8eVar, n2eVar, ceeVar, dvdVar, r5eVar);
                }
                oae oaeVar2 = (oae) concurrentHashMap.putIfAbsent(cls, n);
                if (oaeVar2 != null) {
                    return oaeVar2;
                }
                return n;
            }
            return oaeVar;
        }
        zad.f("messageType");
        return null;
    }
}
