package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class rzg {
    public static final rzg c = new rzg();
    public final hug a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public rzg() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        hug hugVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                hugVar = (hug) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                hugVar = null;
            }
            if (hugVar != null) {
                break;
            }
        }
        this.a = hugVar == null ? new hug() : hugVar;
    }

    public final t0h a(Class cls) {
        boolean z;
        nyg nygVar;
        ssg ssgVar;
        h4h h4hVar;
        jlg jlgVar;
        wvg wvgVar;
        t0h n;
        Class cls2;
        Charset charset = epg.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            t0h t0hVar = (t0h) concurrentHashMap.get(cls);
            if (t0hVar == null) {
                hug hugVar = this.a;
                hugVar.getClass();
                Class cls3 = e1h.a;
                if (!vog.class.isAssignableFrom(cls) && (cls2 = e1h.a) != null && !cls2.isAssignableFrom(cls)) {
                    ej6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                d0h zzb = hugVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (vog.class.isAssignableFrom(cls)) {
                        n = new wxg(e1h.d, tlg.a, zzb.a);
                    } else {
                        h4h h4hVar2 = e1h.b;
                        jlg jlgVar2 = tlg.b;
                        if (jlgVar2 != null) {
                            n = new wxg(h4hVar2, jlgVar2, zzb.a);
                        } else {
                            rfe.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (vog.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        nygVar = uyg.b;
                        if (i == 1) {
                            ssgVar = ssg.b;
                            h4hVar = e1h.d;
                            jlgVar = tlg.a;
                        } else {
                            ssgVar = ssg.b;
                            h4hVar = e1h.d;
                            jlgVar = null;
                        }
                        wvgVar = cwg.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            nygVar = uyg.a;
                            ssgVar = ssg.a;
                            h4hVar = e1h.b;
                            jlgVar = tlg.b;
                            if (jlgVar == null) {
                                rfe.b("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            nygVar = uyg.a;
                            ssgVar = ssg.a;
                            h4hVar = e1h.c;
                            jlgVar = null;
                        }
                        wvgVar = cwg.a;
                    }
                    n = kxg.n(zzb, nygVar, ssgVar, h4hVar, jlgVar, wvgVar);
                }
                t0h t0hVar2 = (t0h) concurrentHashMap.putIfAbsent(cls, n);
                if (t0hVar2 != null) {
                    return t0hVar2;
                }
                return n;
            }
            return t0hVar;
        }
        i3g.j("messageType");
        return null;
    }
}
