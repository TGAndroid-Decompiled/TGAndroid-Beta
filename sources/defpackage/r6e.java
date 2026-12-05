package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class r6e {
    public static final r6e c = new r6e();
    public final h1e a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public r6e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        h1e h1eVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                h1eVar = (h1e) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                h1eVar = null;
            }
            if (h1eVar != null) {
                break;
            }
        }
        this.a = h1eVar == null ? new h1e() : h1eVar;
    }

    public final t7e a(Class cls) {
        boolean z;
        m5e m5eVar;
        szd szdVar;
        hbe hbeVar;
        jsd jsdVar;
        w2e w2eVar;
        t7e n;
        Class cls2;
        Charset charset = dwd.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            t7e t7eVar = (t7e) concurrentHashMap.get(cls);
            if (t7eVar == null) {
                h1e h1eVar = this.a;
                h1eVar.getClass();
                Class cls3 = e8e.a;
                if (!uvd.class.isAssignableFrom(cls) && (cls2 = e8e.a) != null && !cls2.isAssignableFrom(cls)) {
                    zf6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                d7e zzb = h1eVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (uvd.class.isAssignableFrom(cls)) {
                        n = new w4e(e8e.d, ssd.a, zzb.a);
                    } else {
                        hbe hbeVar2 = e8e.b;
                        jsd jsdVar2 = ssd.b;
                        if (jsdVar2 != null) {
                            n = new w4e(hbeVar2, jsdVar2, zzb.a);
                        } else {
                            xob.c("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (uvd.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        m5eVar = t5e.b;
                        if (i == 1) {
                            szdVar = szd.b;
                            hbeVar = e8e.d;
                            jsdVar = ssd.a;
                        } else {
                            szdVar = szd.b;
                            hbeVar = e8e.d;
                            jsdVar = null;
                        }
                        w2eVar = c3e.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            m5eVar = t5e.a;
                            szdVar = szd.a;
                            hbeVar = e8e.b;
                            jsdVar = ssd.b;
                            if (jsdVar == null) {
                                xob.c("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            m5eVar = t5e.a;
                            szdVar = szd.a;
                            hbeVar = e8e.c;
                            jsdVar = null;
                        }
                        w2eVar = c3e.a;
                    }
                    n = k4e.n(zzb, m5eVar, szdVar, hbeVar, jsdVar, w2eVar);
                }
                t7e t7eVar2 = (t7e) concurrentHashMap.putIfAbsent(cls, n);
                if (t7eVar2 != null) {
                    return t7eVar2;
                }
                return n;
            }
            return t7eVar;
        }
        b8d.i("messageType");
        return null;
    }
}
