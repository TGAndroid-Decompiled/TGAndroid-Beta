package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class uje {
    public static final uje c = new uje();
    public final jee a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public uje() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        jee jeeVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                jeeVar = (jee) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                jeeVar = null;
            }
            if (jeeVar != null) {
                break;
            }
        }
        this.a = jeeVar == null ? new jee() : jeeVar;
    }

    public final wke a(Class cls) {
        boolean z;
        pie pieVar;
        uce uceVar;
        koe koeVar;
        l5e l5eVar;
        yfe yfeVar;
        wke n;
        Class cls2;
        Charset charset = g9e.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            wke wkeVar = (wke) concurrentHashMap.get(cls);
            if (wkeVar == null) {
                jee jeeVar = this.a;
                jeeVar.getClass();
                Class cls3 = hle.a;
                if (!x8e.class.isAssignableFrom(cls) && (cls2 = hle.a) != null && !cls2.isAssignableFrom(cls)) {
                    nn6.k("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                fke zzb = jeeVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (x8e.class.isAssignableFrom(cls)) {
                        n = new yhe(hle.d, v5e.a, zzb.a);
                    } else {
                        koe koeVar2 = hle.b;
                        l5e l5eVar2 = v5e.b;
                        if (l5eVar2 != null) {
                            n = new yhe(koeVar2, l5eVar2, zzb.a);
                        } else {
                            wzb.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (x8e.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        pieVar = wie.b;
                        if (i == 1) {
                            uceVar = uce.b;
                            koeVar = hle.d;
                            l5eVar = v5e.a;
                        } else {
                            uceVar = uce.b;
                            koeVar = hle.d;
                            l5eVar = null;
                        }
                        yfeVar = ege.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            pieVar = wie.a;
                            uceVar = uce.a;
                            koeVar = hle.b;
                            l5eVar = v5e.b;
                            if (l5eVar == null) {
                                wzb.b("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            pieVar = wie.a;
                            uceVar = uce.a;
                            koeVar = hle.c;
                            l5eVar = null;
                        }
                        yfeVar = ege.a;
                    }
                    n = mhe.n(zzb, pieVar, uceVar, koeVar, l5eVar, yfeVar);
                }
                wke wkeVar2 = (wke) concurrentHashMap.putIfAbsent(cls, n);
                if (wkeVar2 != null) {
                    return wkeVar2;
                }
                return n;
            }
            return wkeVar;
        }
        ild.c("messageType");
        return null;
    }
}
