package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class vti {
    public static final vti c = new vti();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final dig a = new dig((byte) 2);

    public final yti a(Class cls) {
        boolean z;
        yti j;
        Class cls2;
        Charset charset = jsi.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            yti ytiVar = (yti) concurrentHashMap.get(cls);
            if (ytiVar == null) {
                Class cls3 = zti.a;
                if (!asi.class.isAssignableFrom(cls) && (cls2 = zti.a) != null && !cls2.isAssignableFrom(cls)) {
                    qf6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                xti zzb = ((fti) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (asi.class.isAssignableFrom(cls)) {
                        j = new rti(zti.c, uri.a, zzb.a);
                    } else {
                        iui iuiVar = zti.b;
                        tri triVar = uri.b;
                        if (triVar != null) {
                            j = new rti(iuiVar, triVar, zzb.a);
                        } else {
                            une.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (asi.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = tti.a;
                        bti btiVar = dti.b;
                        iui iuiVar2 = zti.c;
                        tri triVar2 = uri.a;
                        int i2 = hti.a;
                        j = qti.j(zzb, btiVar, iuiVar2, triVar2);
                    } else {
                        int i3 = tti.a;
                        bti btiVar2 = dti.b;
                        iui iuiVar3 = zti.c;
                        int i4 = hti.a;
                        j = qti.j(zzb, btiVar2, iuiVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = tti.a;
                    zsi zsiVar = dti.a;
                    iui iuiVar4 = zti.b;
                    tri triVar3 = uri.b;
                    if (triVar3 != null) {
                        int i6 = hti.a;
                        j = qti.j(zzb, zsiVar, iuiVar4, triVar3);
                    } else {
                        une.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = tti.a;
                    zsi zsiVar2 = dti.a;
                    iui iuiVar5 = zti.b;
                    int i8 = hti.a;
                    j = qti.j(zzb, zsiVar2, iuiVar5, null);
                }
                yti ytiVar2 = (yti) concurrentHashMap.putIfAbsent(cls, j);
                if (ytiVar2 == null) {
                    return j;
                }
                return ytiVar2;
            }
            return ytiVar;
        }
        scg.i("messageType");
        return null;
    }
}
