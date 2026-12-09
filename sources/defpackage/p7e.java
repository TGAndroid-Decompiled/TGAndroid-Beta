package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class p7e {
    public static final p7e c = new p7e();
    public final f2e a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public p7e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        f2e f2eVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                f2eVar = (f2e) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                f2eVar = null;
            }
            if (f2eVar != null) {
                break;
            }
        }
        this.a = f2eVar == null ? new f2e() : f2eVar;
    }

    public final r8e a(Class cls) {
        boolean z;
        k6e k6eVar;
        p0e p0eVar;
        fce fceVar;
        gtd gtdVar;
        u3e u3eVar;
        r8e n;
        Class cls2;
        Charset charset = bxd.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            r8e r8eVar = (r8e) concurrentHashMap.get(cls);
            if (r8eVar == null) {
                f2e f2eVar = this.a;
                f2eVar.getClass();
                Class cls3 = c9e.a;
                if (!swd.class.isAssignableFrom(cls) && (cls2 = c9e.a) != null && !cls2.isAssignableFrom(cls)) {
                    jh6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                b8e zzb = f2eVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (swd.class.isAssignableFrom(cls)) {
                        n = new u5e(c9e.d, ptd.a, zzb.a);
                    } else {
                        fce fceVar2 = c9e.b;
                        gtd gtdVar2 = ptd.b;
                        if (gtdVar2 != null) {
                            n = new u5e(fceVar2, gtdVar2, zzb.a);
                        } else {
                            bqb.d("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (swd.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        k6eVar = r6e.b;
                        if (i == 1) {
                            p0eVar = p0e.b;
                            fceVar = c9e.d;
                            gtdVar = ptd.a;
                        } else {
                            p0eVar = p0e.b;
                            fceVar = c9e.d;
                            gtdVar = null;
                        }
                        u3eVar = a4e.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            k6eVar = r6e.a;
                            p0eVar = p0e.a;
                            fceVar = c9e.b;
                            gtdVar = ptd.b;
                            if (gtdVar == null) {
                                bqb.d("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            k6eVar = r6e.a;
                            p0eVar = p0e.a;
                            fceVar = c9e.c;
                            gtdVar = null;
                        }
                        u3eVar = a4e.a;
                    }
                    n = i5e.n(zzb, k6eVar, p0eVar, fceVar, gtdVar, u3eVar);
                }
                r8e r8eVar2 = (r8e) concurrentHashMap.putIfAbsent(cls, n);
                if (r8eVar2 != null) {
                    return r8eVar2;
                }
                return n;
            }
            return r8eVar;
        }
        c9d.i("messageType");
        return null;
    }
}
