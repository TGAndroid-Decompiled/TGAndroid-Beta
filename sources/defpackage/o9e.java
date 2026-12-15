package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class o9e {
    public static final o9e c = new o9e();
    public final e4e a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public o9e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        e4e e4eVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                e4eVar = (e4e) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                e4eVar = null;
            }
            if (e4eVar != null) {
                break;
            }
        }
        this.a = e4eVar == null ? new e4e() : e4eVar;
    }

    public final qae a(Class cls) {
        boolean z;
        j8e j8eVar;
        p2e p2eVar;
        eee eeeVar;
        fvd fvdVar;
        t5e t5eVar;
        qae n;
        Class cls2;
        Charset charset = azd.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            qae qaeVar = (qae) concurrentHashMap.get(cls);
            if (qaeVar == null) {
                e4e e4eVar = this.a;
                e4eVar.getClass();
                Class cls3 = bbe.a;
                if (!ryd.class.isAssignableFrom(cls) && (cls2 = bbe.a) != null && !cls2.isAssignableFrom(cls)) {
                    ji6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                aae zzb = e4eVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (ryd.class.isAssignableFrom(cls)) {
                        n = new t7e(bbe.d, ovd.a, zzb.a);
                    } else {
                        eee eeeVar2 = bbe.b;
                        fvd fvdVar2 = ovd.b;
                        if (fvdVar2 != null) {
                            n = new t7e(eeeVar2, fvdVar2, zzb.a);
                        } else {
                            vrb.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (ryd.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        j8eVar = q8e.b;
                        if (i == 1) {
                            p2eVar = p2e.b;
                            eeeVar = bbe.d;
                            fvdVar = ovd.a;
                        } else {
                            p2eVar = p2e.b;
                            eeeVar = bbe.d;
                            fvdVar = null;
                        }
                        t5eVar = z5e.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            j8eVar = q8e.a;
                            p2eVar = p2e.a;
                            eeeVar = bbe.b;
                            fvdVar = ovd.b;
                            if (fvdVar == null) {
                                vrb.b("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            j8eVar = q8e.a;
                            p2eVar = p2e.a;
                            eeeVar = bbe.c;
                            fvdVar = null;
                        }
                        t5eVar = z5e.a;
                    }
                    n = h7e.n(zzb, j8eVar, p2eVar, eeeVar, fvdVar, t5eVar);
                }
                qae qaeVar2 = (qae) concurrentHashMap.putIfAbsent(cls, n);
                if (qaeVar2 != null) {
                    return qaeVar2;
                }
                return n;
            }
            return qaeVar;
        }
        bbd.f("messageType");
        return null;
    }
}
