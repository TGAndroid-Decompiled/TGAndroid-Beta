package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class b5e {
    public static final b5e c = new b5e();
    public final rzd a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public b5e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        rzd rzdVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                rzdVar = (rzd) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                rzdVar = null;
            }
            if (rzdVar != null) {
                break;
            }
        }
        this.a = rzdVar == null ? new rzd() : rzdVar;
    }

    public final d6e a(Class cls) {
        boolean z;
        w3e w3eVar;
        cyd cydVar;
        r9e r9eVar;
        tqd tqdVar;
        g1e g1eVar;
        d6e n;
        Class cls2;
        Charset charset = nud.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            d6e d6eVar = (d6e) concurrentHashMap.get(cls);
            if (d6eVar == null) {
                rzd rzdVar = this.a;
                rzdVar.getClass();
                Class cls3 = o6e.a;
                if (!eud.class.isAssignableFrom(cls) && (cls2 = o6e.a) != null && !cls2.isAssignableFrom(cls)) {
                    pf6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                n5e zzb = rzdVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (eud.class.isAssignableFrom(cls)) {
                        n = new g3e(o6e.d, crd.a, zzb.a);
                    } else {
                        r9e r9eVar2 = o6e.b;
                        tqd tqdVar2 = crd.b;
                        if (tqdVar2 != null) {
                            n = new g3e(r9eVar2, tqdVar2, zzb.a);
                        } else {
                            knb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (eud.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        w3eVar = d4e.b;
                        if (i == 1) {
                            cydVar = cyd.b;
                            r9eVar = o6e.d;
                            tqdVar = crd.a;
                        } else {
                            cydVar = cyd.b;
                            r9eVar = o6e.d;
                            tqdVar = null;
                        }
                        g1eVar = m1e.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            w3eVar = d4e.a;
                            cydVar = cyd.a;
                            r9eVar = o6e.b;
                            tqdVar = crd.b;
                            if (tqdVar == null) {
                                knb.g("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            w3eVar = d4e.a;
                            cydVar = cyd.a;
                            r9eVar = o6e.c;
                            tqdVar = null;
                        }
                        g1eVar = m1e.a;
                    }
                    n = u2e.n(zzb, w3eVar, cydVar, r9eVar, tqdVar, g1eVar);
                }
                d6e d6eVar2 = (d6e) concurrentHashMap.putIfAbsent(cls, n);
                if (d6eVar2 != null) {
                    return d6eVar2;
                }
                return n;
            }
            return d6eVar;
        }
        h7d.j("messageType");
        return null;
    }
}
