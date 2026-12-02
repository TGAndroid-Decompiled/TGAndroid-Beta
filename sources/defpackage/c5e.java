package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class c5e {
    public static final c5e c = new c5e();
    public final szd a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public c5e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        szd szdVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                szdVar = (szd) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                szdVar = null;
            }
            if (szdVar != null) {
                break;
            }
        }
        this.a = szdVar == null ? new szd() : szdVar;
    }

    public final e6e a(Class cls) {
        boolean z;
        x3e x3eVar;
        dyd dydVar;
        s9e s9eVar;
        uqd uqdVar;
        h1e h1eVar;
        e6e n;
        Class cls2;
        Charset charset = oud.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            e6e e6eVar = (e6e) concurrentHashMap.get(cls);
            if (e6eVar == null) {
                szd szdVar = this.a;
                szdVar.getClass();
                Class cls3 = p6e.a;
                if (!fud.class.isAssignableFrom(cls) && (cls2 = p6e.a) != null && !cls2.isAssignableFrom(cls)) {
                    of6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                o5e zzb = szdVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (fud.class.isAssignableFrom(cls)) {
                        n = new h3e(p6e.d, drd.a, zzb.a);
                    } else {
                        s9e s9eVar2 = p6e.b;
                        uqd uqdVar2 = drd.b;
                        if (uqdVar2 != null) {
                            n = new h3e(s9eVar2, uqdVar2, zzb.a);
                        } else {
                            knb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (fud.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        x3eVar = e4e.b;
                        if (i == 1) {
                            dydVar = dyd.b;
                            s9eVar = p6e.d;
                            uqdVar = drd.a;
                        } else {
                            dydVar = dyd.b;
                            s9eVar = p6e.d;
                            uqdVar = null;
                        }
                        h1eVar = n1e.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            x3eVar = e4e.a;
                            dydVar = dyd.a;
                            s9eVar = p6e.b;
                            uqdVar = drd.b;
                            if (uqdVar == null) {
                                knb.g("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            x3eVar = e4e.a;
                            dydVar = dyd.a;
                            s9eVar = p6e.c;
                            uqdVar = null;
                        }
                        h1eVar = n1e.a;
                    }
                    n = v2e.n(zzb, x3eVar, dydVar, s9eVar, uqdVar, h1eVar);
                }
                e6e e6eVar2 = (e6e) concurrentHashMap.putIfAbsent(cls, n);
                if (e6eVar2 != null) {
                    return e6eVar2;
                }
                return n;
            }
            return e6eVar;
        }
        h7d.j("messageType");
        return null;
    }
}
