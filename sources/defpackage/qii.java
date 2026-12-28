package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class qii {
    public static final qii c = new qii();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final u6g a = new u6g((byte) 2);

    public final tii a(Class cls) {
        boolean z;
        tii j;
        Class cls2;
        Charset charset = ehi.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            tii tiiVar = (tii) concurrentHashMap.get(cls);
            if (tiiVar == null) {
                Class cls3 = uii.a;
                if (!vgi.class.isAssignableFrom(cls) && (cls2 = uii.a) != null && !cls2.isAssignableFrom(cls)) {
                    ji6.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                sii zzb = ((aii) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (vgi.class.isAssignableFrom(cls)) {
                        j = new mii(uii.c, pgi.a, zzb.a);
                    } else {
                        dji djiVar = uii.b;
                        ogi ogiVar = pgi.b;
                        if (ogiVar != null) {
                            j = new mii(djiVar, ogiVar, zzb.a);
                        } else {
                            vce.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (vgi.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = oii.a;
                        whi whiVar = yhi.b;
                        dji djiVar2 = uii.c;
                        ogi ogiVar2 = pgi.a;
                        int i2 = cii.a;
                        j = lii.j(zzb, whiVar, djiVar2, ogiVar2);
                    } else {
                        int i3 = oii.a;
                        whi whiVar2 = yhi.b;
                        dji djiVar3 = uii.c;
                        int i4 = cii.a;
                        j = lii.j(zzb, whiVar2, djiVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = oii.a;
                    uhi uhiVar = yhi.a;
                    dji djiVar4 = uii.b;
                    ogi ogiVar3 = pgi.b;
                    if (ogiVar3 != null) {
                        int i6 = cii.a;
                        j = lii.j(zzb, uhiVar, djiVar4, ogiVar3);
                    } else {
                        vce.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = oii.a;
                    uhi uhiVar2 = yhi.a;
                    dji djiVar5 = uii.b;
                    int i8 = cii.a;
                    j = lii.j(zzb, uhiVar2, djiVar5, null);
                }
                tii tiiVar2 = (tii) concurrentHashMap.putIfAbsent(cls, j);
                if (tiiVar2 == null) {
                    return j;
                }
                return tiiVar2;
            }
            return tiiVar;
        }
        i1g.h("messageType");
        return null;
    }
}
