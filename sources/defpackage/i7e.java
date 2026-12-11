package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class i7e {
    public static final i7e c = new i7e();
    public final y1e a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public i7e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        y1e y1eVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                y1eVar = (y1e) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                y1eVar = null;
            }
            if (y1eVar != null) {
                break;
            }
        }
        this.a = y1eVar == null ? new y1e() : y1eVar;
    }

    public final k8e a(Class cls) {
        boolean z;
        d6e d6eVar;
        i0e i0eVar;
        ybe ybeVar;
        atd atdVar;
        n3e n3eVar;
        k8e n;
        Class cls2;
        Charset charset = uwd.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            k8e k8eVar = (k8e) concurrentHashMap.get(cls);
            if (k8eVar == null) {
                y1e y1eVar = this.a;
                y1eVar.getClass();
                Class cls3 = v8e.a;
                if (!lwd.class.isAssignableFrom(cls) && (cls2 = v8e.a) != null && !cls2.isAssignableFrom(cls)) {
                    ih6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                u7e zzb = y1eVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (lwd.class.isAssignableFrom(cls)) {
                        n = new n5e(v8e.d, jtd.a, zzb.a);
                    } else {
                        ybe ybeVar2 = v8e.b;
                        atd atdVar2 = jtd.b;
                        if (atdVar2 != null) {
                            n = new n5e(ybeVar2, atdVar2, zzb.a);
                        } else {
                            xpb.d("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (lwd.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        d6eVar = k6e.b;
                        if (i == 1) {
                            i0eVar = i0e.b;
                            ybeVar = v8e.d;
                            atdVar = jtd.a;
                        } else {
                            i0eVar = i0e.b;
                            ybeVar = v8e.d;
                            atdVar = null;
                        }
                        n3eVar = t3e.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            d6eVar = k6e.a;
                            i0eVar = i0e.a;
                            ybeVar = v8e.b;
                            atdVar = jtd.b;
                            if (atdVar == null) {
                                xpb.d("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            d6eVar = k6e.a;
                            i0eVar = i0e.a;
                            ybeVar = v8e.c;
                            atdVar = null;
                        }
                        n3eVar = t3e.a;
                    }
                    n = b5e.n(zzb, d6eVar, i0eVar, ybeVar, atdVar, n3eVar);
                }
                k8e k8eVar2 = (k8e) concurrentHashMap.putIfAbsent(cls, n);
                if (k8eVar2 != null) {
                    return k8eVar2;
                }
                return n;
            }
            return k8eVar;
        }
        t8d.i("messageType");
        return null;
    }
}
