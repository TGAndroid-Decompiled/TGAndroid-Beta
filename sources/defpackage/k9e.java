package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class k9e {
    public static final k9e c = new k9e();
    public final a4e a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public k9e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        a4e a4eVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                a4eVar = (a4e) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                a4eVar = null;
            }
            if (a4eVar != null) {
                break;
            }
        }
        this.a = a4eVar == null ? new a4e() : a4eVar;
    }

    public final mae a(Class cls) {
        boolean z;
        f8e f8eVar;
        l2e l2eVar;
        aee aeeVar;
        bvd bvdVar;
        p5e p5eVar;
        mae n;
        Class cls2;
        Charset charset = wyd.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            mae maeVar = (mae) concurrentHashMap.get(cls);
            if (maeVar == null) {
                a4e a4eVar = this.a;
                a4eVar.getClass();
                Class cls3 = xae.a;
                if (!nyd.class.isAssignableFrom(cls) && (cls2 = xae.a) != null && !cls2.isAssignableFrom(cls)) {
                    gi6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                w9e zzb = a4eVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (nyd.class.isAssignableFrom(cls)) {
                        n = new p7e(xae.d, kvd.a, zzb.a);
                    } else {
                        aee aeeVar2 = xae.b;
                        bvd bvdVar2 = kvd.b;
                        if (bvdVar2 != null) {
                            n = new p7e(aeeVar2, bvdVar2, zzb.a);
                        } else {
                            prb.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (nyd.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        f8eVar = m8e.b;
                        if (i == 1) {
                            l2eVar = l2e.b;
                            aeeVar = xae.d;
                            bvdVar = kvd.a;
                        } else {
                            l2eVar = l2e.b;
                            aeeVar = xae.d;
                            bvdVar = null;
                        }
                        p5eVar = v5e.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            f8eVar = m8e.a;
                            l2eVar = l2e.a;
                            aeeVar = xae.b;
                            bvdVar = kvd.b;
                            if (bvdVar == null) {
                                prb.b("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            f8eVar = m8e.a;
                            l2eVar = l2e.a;
                            aeeVar = xae.c;
                            bvdVar = null;
                        }
                        p5eVar = v5e.a;
                    }
                    n = d7e.n(zzb, f8eVar, l2eVar, aeeVar, bvdVar, p5eVar);
                }
                mae maeVar2 = (mae) concurrentHashMap.putIfAbsent(cls, n);
                if (maeVar2 != null) {
                    return maeVar2;
                }
                return n;
            }
            return maeVar;
        }
        xad.f("messageType");
        return null;
    }
}
