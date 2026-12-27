package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class q5g {
    public static final q5g c = new q5g();
    public final f0g a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public q5g() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        f0g f0gVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                f0gVar = (f0g) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                f0gVar = null;
            }
            if (f0gVar != null) {
                break;
            }
        }
        this.a = f0gVar == null ? new f0g() : f0gVar;
    }

    public final r6g a(Class cls) {
        boolean z;
        l4g l4gVar;
        ryf ryfVar;
        fag fagVar;
        hrf hrfVar;
        u1g u1gVar;
        r6g n;
        Class cls2;
        Charset charset = dvf.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            r6g r6gVar = (r6g) concurrentHashMap.get(cls);
            if (r6gVar == null) {
                f0g f0gVar = this.a;
                f0gVar.getClass();
                Class cls3 = c7g.a;
                if (!uuf.class.isAssignableFrom(cls) && (cls2 = c7g.a) != null && !cls2.isAssignableFrom(cls)) {
                    po6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                c6g zzb = f0gVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (uuf.class.isAssignableFrom(cls)) {
                        n = new u3g(c7g.d, rrf.a, zzb.a);
                    } else {
                        fag fagVar2 = c7g.b;
                        hrf hrfVar2 = rrf.b;
                        if (hrfVar2 != null) {
                            n = new u3g(fagVar2, hrfVar2, zzb.a);
                        } else {
                            dld.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (uuf.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        l4gVar = s4g.b;
                        if (i == 1) {
                            ryfVar = ryf.b;
                            fagVar = c7g.d;
                            hrfVar = rrf.a;
                        } else {
                            ryfVar = ryf.b;
                            fagVar = c7g.d;
                            hrfVar = null;
                        }
                        u1gVar = a2g.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            l4gVar = s4g.a;
                            ryfVar = ryf.a;
                            fagVar = c7g.b;
                            hrfVar = rrf.b;
                            if (hrfVar == null) {
                                dld.b("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            l4gVar = s4g.a;
                            ryfVar = ryf.a;
                            fagVar = c7g.c;
                            hrfVar = null;
                        }
                        u1gVar = a2g.a;
                    }
                    n = i3g.n(zzb, l4gVar, ryfVar, fagVar, hrfVar, u1gVar);
                }
                r6g r6gVar2 = (r6g) concurrentHashMap.putIfAbsent(cls, n);
                if (r6gVar2 != null) {
                    return r6gVar2;
                }
                return n;
            }
            return r6gVar;
        }
        yaf.i("messageType");
        return null;
    }
}
