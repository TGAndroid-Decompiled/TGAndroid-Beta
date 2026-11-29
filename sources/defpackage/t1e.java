package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class t1e {
    public static final t1e c = new t1e();
    public final jwd a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public t1e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        jwd jwdVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                jwdVar = (jwd) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                jwdVar = null;
            }
            if (jwdVar != null) {
                break;
            }
        }
        this.a = jwdVar == null ? new jwd() : jwdVar;
    }

    public final v2e a(Class cls) {
        boolean z;
        o0e o0eVar;
        tud tudVar;
        j6e j6eVar;
        jnd jndVar;
        yxd yxdVar;
        v2e n;
        Class cls2;
        Charset charset = erd.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            v2e v2eVar = (v2e) concurrentHashMap.get(cls);
            if (v2eVar == null) {
                jwd jwdVar = this.a;
                jwdVar.getClass();
                Class cls3 = g3e.a;
                if (!vqd.class.isAssignableFrom(cls) && (cls2 = g3e.a) != null && !cls2.isAssignableFrom(cls)) {
                    no5.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                f2e zzb = jwdVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (vqd.class.isAssignableFrom(cls)) {
                        n = new xzd(g3e.d, tnd.a, zzb.a);
                    } else {
                        j6e j6eVar2 = g3e.b;
                        jnd jndVar2 = tnd.b;
                        if (jndVar2 != null) {
                            n = new xzd(j6eVar2, jndVar2, zzb.a);
                        } else {
                            okb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (vqd.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        o0eVar = v0e.b;
                        if (i == 1) {
                            tudVar = tud.b;
                            j6eVar = g3e.d;
                            jndVar = tnd.a;
                        } else {
                            tudVar = tud.b;
                            j6eVar = g3e.d;
                            jndVar = null;
                        }
                        yxdVar = eyd.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            o0eVar = v0e.a;
                            tudVar = tud.a;
                            j6eVar = g3e.b;
                            jndVar = tnd.b;
                            if (jndVar == null) {
                                okb.g("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            o0eVar = v0e.a;
                            tudVar = tud.a;
                            j6eVar = g3e.c;
                            jndVar = null;
                        }
                        yxdVar = eyd.a;
                    }
                    n = mzd.n(zzb, o0eVar, tudVar, j6eVar, jndVar, yxdVar);
                }
                v2e v2eVar2 = (v2e) concurrentHashMap.putIfAbsent(cls, n);
                if (v2eVar2 != null) {
                    return v2eVar2;
                }
                return n;
            }
            return v2eVar;
        }
        w3d.j("messageType");
        return null;
    }
}
