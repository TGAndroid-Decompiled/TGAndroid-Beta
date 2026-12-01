package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class d4e {
    public static final d4e c = new d4e();
    public final syd a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public d4e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        syd sydVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                sydVar = (syd) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                sydVar = null;
            }
            if (sydVar != null) {
                break;
            }
        }
        this.a = sydVar == null ? new syd() : sydVar;
    }

    public final f5e a(Class cls) {
        boolean z;
        x2e x2eVar;
        dxd dxdVar;
        t8e t8eVar;
        upd updVar;
        h0e h0eVar;
        f5e n;
        Class cls2;
        Charset charset = ptd.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            f5e f5eVar = (f5e) concurrentHashMap.get(cls);
            if (f5eVar == null) {
                syd sydVar = this.a;
                sydVar.getClass();
                Class cls3 = q5e.a;
                if (!gtd.class.isAssignableFrom(cls) && (cls2 = q5e.a) != null && !cls2.isAssignableFrom(cls)) {
                    te6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                p4e zzb = sydVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (gtd.class.isAssignableFrom(cls)) {
                        n = new h2e(q5e.d, dqd.a, zzb.a);
                    } else {
                        t8e t8eVar2 = q5e.b;
                        upd updVar2 = dqd.b;
                        if (updVar2 != null) {
                            n = new h2e(t8eVar2, updVar2, zzb.a);
                        } else {
                            rmb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (gtd.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        x2eVar = e3e.b;
                        if (i == 1) {
                            dxdVar = dxd.b;
                            t8eVar = q5e.d;
                            updVar = dqd.a;
                        } else {
                            dxdVar = dxd.b;
                            t8eVar = q5e.d;
                            updVar = null;
                        }
                        h0eVar = n0e.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            x2eVar = e3e.a;
                            dxdVar = dxd.a;
                            t8eVar = q5e.b;
                            updVar = dqd.b;
                            if (updVar == null) {
                                rmb.g("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            x2eVar = e3e.a;
                            dxdVar = dxd.a;
                            t8eVar = q5e.c;
                            updVar = null;
                        }
                        h0eVar = n0e.a;
                    }
                    n = v1e.n(zzb, x2eVar, dxdVar, t8eVar, updVar, h0eVar);
                }
                f5e f5eVar2 = (f5e) concurrentHashMap.putIfAbsent(cls, n);
                if (f5eVar2 != null) {
                    return f5eVar2;
                }
                return n;
            }
            return f5eVar;
        }
        u5d.j("messageType");
        return null;
    }
}
