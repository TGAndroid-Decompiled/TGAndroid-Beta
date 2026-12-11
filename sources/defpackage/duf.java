package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class duf {
    public static final duf c = new duf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final xhd a = new xhd((byte) 2);

    public final guf a(Class cls) {
        boolean z;
        guf j;
        Class cls2;
        Charset charset = rsf.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            guf gufVar = (guf) concurrentHashMap.get(cls);
            if (gufVar == null) {
                Class cls3 = huf.a;
                if (!isf.class.isAssignableFrom(cls) && (cls2 = huf.a) != null && !cls2.isAssignableFrom(cls)) {
                    ih6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                fuf zzb = ((ntf) this.a.a).zzb(cls);
                if ((zzb.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (isf.class.isAssignableFrom(cls)) {
                        j = new ztf(huf.c, csf.a, zzb.a);
                    } else {
                        quf qufVar = huf.b;
                        bsf bsfVar = csf.b;
                        if (bsfVar != null) {
                            j = new ztf(qufVar, bsfVar, zzb.a);
                        } else {
                            xpb.d("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else if (isf.class.isAssignableFrom(cls)) {
                    if (zzb.a() - 1 != 1) {
                        int i = buf.a;
                        jtf jtfVar = ltf.b;
                        quf qufVar2 = huf.c;
                        bsf bsfVar2 = csf.a;
                        int i2 = ptf.a;
                        j = ytf.j(zzb, jtfVar, qufVar2, bsfVar2);
                    } else {
                        int i3 = buf.a;
                        jtf jtfVar2 = ltf.b;
                        quf qufVar3 = huf.c;
                        int i4 = ptf.a;
                        j = ytf.j(zzb, jtfVar2, qufVar3, null);
                    }
                } else if (zzb.a() - 1 != 1) {
                    int i5 = buf.a;
                    htf htfVar = ltf.a;
                    quf qufVar4 = huf.b;
                    bsf bsfVar3 = csf.b;
                    if (bsfVar3 != null) {
                        int i6 = ptf.a;
                        j = ytf.j(zzb, htfVar, qufVar4, bsfVar3);
                    } else {
                        xpb.d("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                } else {
                    int i7 = buf.a;
                    htf htfVar2 = ltf.a;
                    quf qufVar5 = huf.b;
                    int i8 = ptf.a;
                    j = ytf.j(zzb, htfVar2, qufVar5, null);
                }
                guf gufVar2 = (guf) concurrentHashMap.putIfAbsent(cls, j);
                if (gufVar2 == null) {
                    return j;
                }
                return gufVar2;
            }
            return gufVar;
        }
        t8d.i("messageType");
        return null;
    }
}
