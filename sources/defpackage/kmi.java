package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class kmi {
    public static final kmi c = new kmi();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final oag a = new oag((byte) 2);

    public final nmi a(Class cls) {
        boolean z;
        nmi j;
        Class cls2;
        Charset charset = yki.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            nmi nmiVar = (nmi) concurrentHashMap.get(cls);
            if (nmiVar == null) {
                Class cls3 = omi.a;
                if (!pki.class.isAssignableFrom(cls) && (cls2 = omi.a) != null && !cls2.isAssignableFrom(cls)) {
                    ej6.j("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                mmi zzb = ((uli) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (pki.class.isAssignableFrom(cls)) {
                        j = new gmi(omi.c, jki.a, zzb.a);
                    } else {
                        xmi xmiVar = omi.b;
                        iki ikiVar = jki.b;
                        if (ikiVar != null) {
                            j = new gmi(xmiVar, ikiVar, zzb.a);
                        } else {
                            rfe.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (pki.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = imi.a;
                        qli qliVar = sli.b;
                        xmi xmiVar2 = omi.c;
                        iki ikiVar2 = jki.a;
                        int i2 = wli.a;
                        j = fmi.j(zzb, qliVar, xmiVar2, ikiVar2);
                    } else {
                        int i3 = imi.a;
                        qli qliVar2 = sli.b;
                        xmi xmiVar3 = omi.c;
                        int i4 = wli.a;
                        j = fmi.j(zzb, qliVar2, xmiVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = imi.a;
                    oli oliVar = sli.a;
                    xmi xmiVar4 = omi.b;
                    iki ikiVar3 = jki.b;
                    if (ikiVar3 != null) {
                        int i6 = wli.a;
                        j = fmi.j(zzb, oliVar, xmiVar4, ikiVar3);
                    } else {
                        rfe.b("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = imi.a;
                    oli oliVar2 = sli.a;
                    xmi xmiVar5 = omi.b;
                    int i8 = wli.a;
                    j = fmi.j(zzb, oliVar2, xmiVar5, null);
                }
                nmi nmiVar2 = (nmi) concurrentHashMap.putIfAbsent(cls, j);
                if (nmiVar2 == null) {
                    return j;
                }
                return nmiVar2;
            }
            return nmiVar;
        }
        i3g.j("messageType");
        return null;
    }
}
