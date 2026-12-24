package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class kme {
    public static final kme c = new kme();
    public final zge a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public kme() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        zge zgeVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                zgeVar = (zge) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                zgeVar = null;
            }
            if (zgeVar != null) {
                break;
            }
        }
        this.a = zgeVar == null ? new zge() : zgeVar;
    }

    public final lne a(Class cls) {
        boolean z;
        fle fleVar;
        lfe lfeVar;
        zqe zqeVar;
        a8e a8eVar;
        oie oieVar;
        lne n;
        Class cls2;
        Charset charset = vbe.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            lne lneVar = (lne) concurrentHashMap.get(cls);
            if (lneVar == null) {
                zge zgeVar = this.a;
                zgeVar.getClass();
                Class cls3 = wne.a;
                if (!mbe.class.isAssignableFrom(cls) && (cls2 = wne.a) != null && !cls2.isAssignableFrom(cls)) {
                    wo6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                vme zzb = zgeVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (mbe.class.isAssignableFrom(cls)) {
                        n = new oke(wne.d, k8e.a, zzb.a);
                    } else {
                        zqe zqeVar2 = wne.b;
                        a8e a8eVar2 = k8e.b;
                        if (a8eVar2 != null) {
                            n = new oke(zqeVar2, a8eVar2, zzb.a);
                        } else {
                            w5c.h("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (mbe.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        fleVar = mle.b;
                        if (i == 1) {
                            lfeVar = lfe.b;
                            zqeVar = wne.d;
                            a8eVar = k8e.a;
                        } else {
                            lfeVar = lfe.b;
                            zqeVar = wne.d;
                            a8eVar = null;
                        }
                        oieVar = uie.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            fleVar = mle.a;
                            lfeVar = lfe.a;
                            zqeVar = wne.b;
                            a8eVar = k8e.b;
                            if (a8eVar == null) {
                                w5c.h("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            fleVar = mle.a;
                            lfeVar = lfe.a;
                            zqeVar = wne.c;
                            a8eVar = null;
                        }
                        oieVar = uie.a;
                    }
                    n = cke.n(zzb, fleVar, lfeVar, zqeVar, a8eVar, oieVar);
                }
                lne lneVar2 = (lne) concurrentHashMap.putIfAbsent(cls, n);
                if (lneVar2 != null) {
                    return lneVar2;
                }
                return n;
            }
            return lneVar;
        }
        uod.j("messageType");
        return null;
    }
}
