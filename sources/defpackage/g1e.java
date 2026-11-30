package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class g1e {
    public static final g1e c = new g1e();
    public final vvd a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public g1e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        vvd vvdVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                vvdVar = (vvd) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                vvdVar = null;
            }
            if (vvdVar != null) {
                break;
            }
        }
        this.a = vvdVar == null ? new vvd() : vvdVar;
    }

    public final i2e a(Class cls) {
        boolean z;
        b0e b0eVar;
        hud hudVar;
        w5e w5eVar;
        xmd xmdVar;
        lxd lxdVar;
        i2e n;
        Class cls2;
        Charset charset = sqd.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            i2e i2eVar = (i2e) concurrentHashMap.get(cls);
            if (i2eVar == null) {
                vvd vvdVar = this.a;
                vvdVar.getClass();
                Class cls3 = t2e.a;
                if (!jqd.class.isAssignableFrom(cls) && (cls2 = t2e.a) != null && !cls2.isAssignableFrom(cls)) {
                    kr5.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                s1e zzb = vvdVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (jqd.class.isAssignableFrom(cls)) {
                        n = new kzd(t2e.d, hnd.a, zzb.a);
                    } else {
                        w5e w5eVar2 = t2e.b;
                        xmd xmdVar2 = hnd.b;
                        if (xmdVar2 != null) {
                            n = new kzd(w5eVar2, xmdVar2, zzb.a);
                        } else {
                            wtb.i("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (jqd.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        b0eVar = i0e.b;
                        if (i == 1) {
                            hudVar = hud.b;
                            w5eVar = t2e.d;
                            xmdVar = hnd.a;
                        } else {
                            hudVar = hud.b;
                            w5eVar = t2e.d;
                            xmdVar = null;
                        }
                        lxdVar = rxd.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            b0eVar = i0e.a;
                            hudVar = hud.a;
                            w5eVar = t2e.b;
                            xmdVar = hnd.b;
                            if (xmdVar == null) {
                                wtb.i("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            b0eVar = i0e.a;
                            hudVar = hud.a;
                            w5eVar = t2e.c;
                            xmdVar = null;
                        }
                        lxdVar = rxd.a;
                    }
                    n = zyd.n(zzb, b0eVar, hudVar, w5eVar, xmdVar, lxdVar);
                }
                i2e i2eVar2 = (i2e) concurrentHashMap.putIfAbsent(cls, n);
                if (i2eVar2 != null) {
                    return i2eVar2;
                }
                return n;
            }
            return i2eVar;
        }
        m6d.h("messageType");
        return null;
    }
}
