package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class f7h {
    public static final f7h c = new f7h();
    public final v1h a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public f7h() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        v1h v1hVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                v1hVar = (v1h) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                v1hVar = null;
            }
            if (v1hVar != null) {
                break;
            }
        }
        this.a = v1hVar == null ? new v1h() : v1hVar;
    }

    public final h8h a(Class cls) {
        boolean z;
        b6h b6hVar;
        g0h g0hVar;
        vbh vbhVar;
        ysg ysgVar;
        k3h k3hVar;
        h8h n;
        Class cls2;
        Charset charset = twg.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            h8h h8hVar = (h8h) concurrentHashMap.get(cls);
            if (h8hVar == null) {
                v1h v1hVar = this.a;
                v1hVar.getClass();
                Class cls3 = s8h.a;
                if (!kwg.class.isAssignableFrom(cls) && (cls2 = s8h.a) != null && !cls2.isAssignableFrom(cls)) {
                    qf6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                r7h zzb = v1hVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (kwg.class.isAssignableFrom(cls)) {
                        n = new k5h(s8h.d, itg.a, zzb.a);
                    } else {
                        vbh vbhVar2 = s8h.b;
                        ysg ysgVar2 = itg.b;
                        if (ysgVar2 != null) {
                            n = new k5h(vbhVar2, ysgVar2, zzb.a);
                        } else {
                            une.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (kwg.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        b6hVar = i6h.b;
                        if (i == 1) {
                            g0hVar = g0h.b;
                            vbhVar = s8h.d;
                            ysgVar = itg.a;
                        } else {
                            g0hVar = g0h.b;
                            vbhVar = s8h.d;
                            ysgVar = null;
                        }
                        k3hVar = q3h.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            b6hVar = i6h.a;
                            g0hVar = g0h.a;
                            vbhVar = s8h.b;
                            ysgVar = itg.b;
                            if (ysgVar == null) {
                                une.b("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            b6hVar = i6h.a;
                            g0hVar = g0h.a;
                            vbhVar = s8h.c;
                            ysgVar = null;
                        }
                        k3hVar = q3h.a;
                    }
                    n = y4h.n(zzb, b6hVar, g0hVar, vbhVar, ysgVar, k3hVar);
                }
                h8h h8hVar2 = (h8h) concurrentHashMap.putIfAbsent(cls, n);
                if (h8hVar2 != null) {
                    return h8hVar2;
                }
                return n;
            }
            return h8hVar;
        }
        scg.i("messageType");
        return null;
    }
}
