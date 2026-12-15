package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class a9e {
    public static final a9e c = new a9e();
    public final q3e a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public a9e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        q3e q3eVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                q3eVar = (q3e) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                q3eVar = null;
            }
            if (q3eVar != null) {
                break;
            }
        }
        this.a = q3eVar == null ? new q3e() : q3eVar;
    }

    public final cae a(Class cls) {
        boolean z;
        v7e v7eVar;
        b2e b2eVar;
        qde qdeVar;
        rud rudVar;
        f5e f5eVar;
        cae n;
        Class cls2;
        Charset charset = myd.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            cae caeVar = (cae) concurrentHashMap.get(cls);
            if (caeVar == null) {
                q3e q3eVar = this.a;
                q3eVar.getClass();
                Class cls3 = nae.a;
                if (!dyd.class.isAssignableFrom(cls) && (cls2 = nae.a) != null && !cls2.isAssignableFrom(cls)) {
                    ei6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                m9e zzb = q3eVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (dyd.class.isAssignableFrom(cls)) {
                        n = new f7e(nae.d, avd.a, zzb.a);
                    } else {
                        qde qdeVar2 = nae.b;
                        rud rudVar2 = avd.b;
                        if (rudVar2 != null) {
                            n = new f7e(qdeVar2, rudVar2, zzb.a);
                        } else {
                            irb.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (dyd.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        v7eVar = c8e.b;
                        if (i == 1) {
                            b2eVar = b2e.b;
                            qdeVar = nae.d;
                            rudVar = avd.a;
                        } else {
                            b2eVar = b2e.b;
                            qdeVar = nae.d;
                            rudVar = null;
                        }
                        f5eVar = l5e.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            v7eVar = c8e.a;
                            b2eVar = b2e.a;
                            qdeVar = nae.b;
                            rudVar = avd.b;
                            if (rudVar == null) {
                                irb.b("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            v7eVar = c8e.a;
                            b2eVar = b2e.a;
                            qdeVar = nae.c;
                            rudVar = null;
                        }
                        f5eVar = l5e.a;
                    }
                    n = t6e.n(zzb, v7eVar, b2eVar, qdeVar, rudVar, f5eVar);
                }
                cae caeVar2 = (cae) concurrentHashMap.putIfAbsent(cls, n);
                if (caeVar2 != null) {
                    return caeVar2;
                }
                return n;
            }
            return caeVar;
        }
        oad.f("messageType");
        return null;
    }
}
